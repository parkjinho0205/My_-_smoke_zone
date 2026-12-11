package command.zone;

import java.util.List;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import dao.ZoneDao;
import dto.ZoneDto;

public class ZoneSaver {

	private ZoneDao dao = ZoneDao.getDao();
	private String syncStart;

	public ZoneSaver(String syncStart) {
		this.syncStart = syncStart;
	}

	// ===== 읽은 데이터 전체 저장 → 결과 문구 =====
	public String saveAll(ApiSource src, List<Map<String, String>> rows) {
		int total = rows.size(), added = 0, updated = 0, skipped = 0, closed = 0;
		for (Map<String, String> row : rows) {
			int res = saveRow(src, row);
			if (res == 1) added++;
			else if (res == 2) updated++;
			else skipped++;
		}
		if (total > 0 && added + updated > 0) {   // 하나도 못 읽었으면 폐쇄 처리 안 함
			closed = dao.closeMissing(syncStart, src.code);
		}
		return src.label + " " + total + "건 : 신규 " + added + " / 갱신 " + updated
				+ " / 폐쇄 " + closed + (skipped > 0 ? " / 좌표없음 " + skipped : "");
	}

	// ===== 한 건 : 1 = 신규, 2 = 갱신, 0 = 건너뜀 =====
	private int saveRow(ApiSource src, Map<String, String> row) {
		double[] pos = toPos(ApiReader.pick(row, src.latKey), ApiReader.pick(row, src.lngKey));

		// 좌표가 없으면 주소로 찾기
		String geoAddr = null;
		if (pos == null) {
			String[] g = addrToPos(ApiReader.pick(row, src.addrKey));
			if (g != null) {
				pos = toPos(g[0], g[1]);
				geoAddr = g[2];
			}
		}
		if (pos == null) {
			System.out.println("[좌표 못찾음] " + ApiReader.pick(row, src.addrKey));
			return 0;
		}

		String lat = String.format("%.6f", pos[0]);
		String lng = String.format("%.6f", pos[1]);
		String sourceId = src.code + ":" + lat + "," + lng;

		String type = ApiReader.pick(row, src.typeKey);
		String manager = ApiReader.pick(row, src.managerKey);

		if (dao.existsSource(sourceId)) {
			ZoneDto dto = new ZoneDto(null, null, null, lat, lng, type, manager, "public", sourceId, syncStart);
			return dao.zoneUpdateFromApi(dto) > 0 ? 2 : 0;
		}

		String name = ApiReader.pick(row, src.nameKey);
		String address = geoAddr != null ? geoAddr : ApiReader.pick(row, src.addrKey);
		if (name == null || address == null) {
			String[] na = coordToName(lat, lng);
			if (na != null) {
				if (name == null) name = na[0];
				if (address == null) address = na[1];
			}
		}
		if (name == null) name = src.label + " 흡연구역";

		ZoneDto dto = new ZoneDto(dao.getNextNo(), name, address, lat, lng, type, manager, "public", sourceId, syncStart);
		return dao.zoneSave(dto) > 0 ? 1 : 0;
	}

	// ===== 좌표 검사 =====
	private double[] toPos(String latStr, String lngStr) {
		try {
			double lat = Double.parseDouble(latStr);
			double lng = Double.parseDouble(lngStr);
			if (lat > 100 && lng < 100) { double t = lat; lat = lng; lng = t; }
			if (lat < 33 || lat > 39 || lng < 124 || lng > 132) return null;
			return new double[]{ lat, lng };
		} catch (Exception e) {
			return null;
		}
	}

	// ===== 좌표 → [이름, 주소] (카카오) =====
	private String[] coordToName(String lat, String lng) {
		try {
			String json = ApiReader.call("https://dapi.kakao.com/v2/local/geo/coord2address.json?x=" + lng + "&y=" + lat,
					"KakaoAK " + ApiSources.KAKAO_REST_KEY);
			JsonArray docs = JsonParser.parseString(json).getAsJsonObject().getAsJsonArray("documents");
			if (docs == null || docs.size() == 0) return null;
			JsonObject d = docs.get(0).getAsJsonObject();

			JsonObject road = d.has("road_address") && !d.get("road_address").isJsonNull() ? d.getAsJsonObject("road_address") : null;
			JsonObject jibun = d.getAsJsonObject("address");

			String address = road != null ? road.get("address_name").getAsString() : jibun.get("address_name").getAsString();
			String building = road != null ? road.get("building_name").getAsString().trim() : "";
			String name = !building.equals("") ? building + " 흡연구역"
					: jibun.get("region_1depth_name").getAsString() + " "
					+ jibun.get("region_2depth_name").getAsString() + " "
					+ jibun.get("region_3depth_name").getAsString() + " 흡연구역";
			return new String[]{ name, address };
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	// ===== 주소 → [위도, 경도, 정리된 주소] (카카오) =====
	private String[] addrToPos(String q) {
		if (q == null || q.trim().isEmpty()) return null;

		// 0) 주소 다듬기
		q = q.replaceAll("\\s+", " ").trim();
		q = q.replaceAll("(\\S+) \\1(?= |$)", "$1");                 // "강서구 강서구" → "강서구"
		q = q.replaceAll("(\\S)\\s+(\\d+(로|길))", "$1$2");          // "마곡중앙 8로" → "마곡중앙8로"
		q = q.replaceAll("(\\S)\\s+(\\d+(로|길))", "$1$2");          // "8로 1길" → "8로1길" (두 번)

		// 1) 도로명 + 건물번호까지만 잘라서 주소 검색
		//    "서울특별시 강서구 마곡중앙8로1길 16 1층 2곳" → "서울특별시 강서구 마곡중앙8로1길 16"
		java.util.regex.Matcher m = java.util.regex.Pattern
				.compile("^(.*?(로|길)\\s*\\d+(-\\d+)?)(?![\\d로길가])")
				.matcher(q);
		String core = m.find() ? m.group(1) : q;
		String[] r = kakaoSearch("address", core);

		// 2) 못 찾으면 잘라낸 주소로 장소 검색
		if (r == null && !core.equals(q)) r = kakaoSearch("keyword", core);

		// 3) 그래도 못 찾으면 전체 문장으로 장소 검색
		if (r == null) r = kakaoSearch("keyword", q);
		// 4) 끝 단어를 하나씩 빼면서 장소 검색
		//	   "서울특별시 양천구 해누리타운 4층 옥외정원" → "... 해누리타운 4층" → "... 해누리타운"
		String[] w = q.split(" ");
		for (int n = w.length - 1; r == null && n >= 3; n--) {
			r = kakaoSearch("keyword", String.join(" ", java.util.Arrays.copyOf(w, n)));
		}
		return r;
	}

	private String[] kakaoSearch(String type, String q) {
		try {
			String url = "https://dapi.kakao.com/v2/local/search/" + type + ".json?query="
					+ java.net.URLEncoder.encode(q, "UTF-8");
			String json = ApiReader.call(url, "KakaoAK " + ApiSources.KAKAO_REST_KEY);
			JsonArray docs = JsonParser.parseString(json).getAsJsonObject().getAsJsonArray("documents");
			if (docs == null || docs.size() == 0) return null;
			JsonObject d = docs.get(0).getAsJsonObject();

			String addr;
			if (type.equals("address")) {
				addr = d.get("address_name").getAsString();
			} else {
				String road = d.has("road_address_name") ? d.get("road_address_name").getAsString() : "";
				addr = !road.equals("") ? road : d.get("address_name").getAsString();
			}
			return new String[]{ d.get("y").getAsString(), d.get("x").getAsString(), addr };
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}