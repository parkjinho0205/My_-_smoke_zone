package command.zone;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiReader {

	private static final int PAGE_SIZE = 500;   // 한 번에 받을 개수
	private static final int MAX_PAGE = 50;     // 혹시 모를 무한 반복 방지

	// 지역 하나의 전체 데이터 (모든 페이지)
	public static List<Map<String, String>> readAll(ApiSource src) throws Exception {
		List<Map<String, String>> all = new ArrayList<Map<String, String>>();
		String key = rowKey(src);   // 목록을 찾을 때 쓸 항목

		for (int page = 1; page <= MAX_PAGE; page++) {
			String url = src.url + (src.url.contains("?") ? "&" : "?")
					+ src.pageParam + "=" + page + "&" + src.sizeParam + "=" + PAGE_SIZE;
			String text = call(url, null).trim();

			List<Map<String, String>> rows = text.startsWith("<") ? parseXml(text, key) : parseJson(text, key);
			all.addAll(rows);
			if (page == 1 && !rows.isEmpty()) System.out.println("[항목] " + src.label + " : " + rows.get(0).keySet());
			if (rows.size() < PAGE_SIZE) break;
		}
		return all;
	}
	// 목록을 찾을 때 쓸 항목 : 위도가 없으면 주소, 주소도 없으면 이름
	private static String rowKey(ApiSource src) {
		String[] cands = { src.latKey, src.addrKey, src.nameKey };
		for (String c : cands) {
			if (c == null) continue;
			for (String part : c.split("[|+]")) {
				part = part.trim();
				if (!part.equals("") && !part.startsWith("=")) return part;
			}
		}
		return null;
	}

	// 주소 호출 → 결과 문자열
	// 시간 초과나 서버 오류(5xx)면 3초 쉬고 최대 3번까지 다시 시도
	public static String call(String apiUrl, String auth) throws Exception {
		Exception last = null;
		for (int tryNo = 1; tryNo <= 3; tryNo++) {
			try {
				HttpURLConnection con = (HttpURLConnection) new URL(apiUrl).openConnection();
				con.setRequestMethod("GET");
				if (auth != null) con.setRequestProperty("Authorization", auth);
				con.setConnectTimeout(10000);
				con.setReadTimeout(30000);

				int code = con.getResponseCode();
				if (code >= 500) {   // 서버 쪽 오류 : 잠깐 뒤 다시
					last = new java.io.IOException("서버 오류 " + code);
					System.out.println("[재시도] " + tryNo + "번째 서버 오류 " + code);
					Thread.sleep(3000);
					continue;
				}

				BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
				StringBuilder sb = new StringBuilder();
				String line;
				while ((line = br.readLine()) != null) sb.append(line);
				br.close();
				return sb.toString();
			} catch (java.net.SocketTimeoutException e) {
				last = e;
				System.out.println("[재시도] " + tryNo + "번째 시간 초과");
				Thread.sleep(3000);
			}
		}
		throw last;
	}

	// "a|b" : a 가 없으면 b
	// "a+b" : a 와 b 를 띄어쓰기로 이어 붙임
	// "=글자" : 항목이 아니라 그 글자를 그대로 씀
	public static String pick(Map<String, String> row, String keys) {
		if (keys == null) return null;
		for (String alt : keys.split("\\|")) {
			StringBuilder sb = new StringBuilder();
			boolean found = false;
			for (String part : alt.split("\\+")) {
				part = part.trim();
				String v = part.startsWith("=") ? part.substring(1) : row.get(part);
				if (v != null && !v.trim().equals("")) {
					if (sb.length() > 0) sb.append(" ");
					sb.append(v.trim());
					if (!part.startsWith("=")) found = true;
				}
			}
			if (found) return sb.toString();
		}
		return null;
	}

	private static String first(String keys) {
		return keys.split("\\|")[0].trim();
	}

	// ----- JSON -----
	private static List<Map<String, String>> parseJson(String json, String key) {
		List<Map<String, String>> rows = new ArrayList<Map<String, String>>();
		JsonElement root = JsonParser.parseString(json);
		JsonArray arr = findArray(root, key);
		if (arr == null) arr = findArray(root, null);   // 키로 못 찾으면 아무 목록이나
		if (arr == null) return rows;

		for (JsonElement e : arr) {
			if (!e.isJsonObject()) continue;
			Map<String, String> row = new HashMap<String, String>();
			for (Map.Entry<String, JsonElement> en : e.getAsJsonObject().entrySet()) {
				JsonElement v = en.getValue();
				String val = (v == null || v.isJsonNull()) ? "" : (v.isJsonPrimitive() ? v.getAsString() : v.toString());
				row.put(en.getKey().trim().replaceAll("\\s+", " "), val);   // 공백 여러 칸 → 한 칸
			}
			rows.add(row);
		}
		return rows;
	}

	// key 가 null 이면 '객체가 든 첫 번째 목록'을 찾음
	private static JsonArray findArray(JsonElement el, String key) {
		if (el == null || el.isJsonNull()) return null;
		if (el.isJsonArray()) {
			JsonArray a = el.getAsJsonArray();
			if (a.size() > 0 && a.get(0).isJsonObject()
					&& (key == null || a.get(0).getAsJsonObject().has(key))) return a;
			for (JsonElement c : a) {
				JsonArray r = findArray(c, key);
				if (r != null) return r;
			}
		} else if (el.isJsonObject()) {
			for (Map.Entry<String, JsonElement> en : el.getAsJsonObject().entrySet()) {
				JsonArray r = findArray(en.getValue(), key);
				if (r != null) return r;
			}
		}
		return null;
	}

	// ----- XML : 위도 항목을 자식으로 가진 태그를 한 건으로 봄 -----
	private static List<Map<String, String>> parseXml(String text, String latKey) throws Exception {
		List<Map<String, String>> rows = new ArrayList<Map<String, String>>();
		Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
				.parse(new InputSource(new StringReader(text)));
		NodeList all = doc.getElementsByTagName(latKey);
		for (int i = 0; i < all.getLength(); i++) {
			Node item = all.item(i).getParentNode();
			Map<String, String> m = new HashMap<String, String>();
			NodeList kids = item.getChildNodes();
			for (int j = 0; j < kids.getLength(); j++) {
				Node k = kids.item(j);
				if (k instanceof Element) m.put(k.getNodeName(), k.getTextContent());
			}
			rows.add(m);
		}
		return rows;
	}

	
}