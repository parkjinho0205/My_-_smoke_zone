package command.zone;

import java.util.ArrayList;
import java.util.List;

public class ApiSources {

	// 인증키 (여러 지역이 같은 키를 쓰면 여기서 한 번만)
	private static final String DATA_GO_KEY = "20c7e512ee39d70966ac0373a65bb6703ca3b0512ed00f03a082fcbaaa90716d";
	public static final String KAKAO_REST_KEY = "fe273a47a0098af109ccb19ac33b3029";

	public static List<ApiSource> getList() {
		List<ApiSource> list = new ArrayList<ApiSource>();

		// 공공데이터포털 (odcloud) : 이름, 주소 없음 → 좌표로 생성
		list.add(new ApiSource("YOUNGSAN", "서울특별시 용산구",
				"https://api.odcloud.kr/api/15073796/v1/uddi:17fbd06c-45bb-48aa-9be7-b26dbc708c9c?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"서울특별시 용산구 설치 위치", "서울특별시 용산구 설치 위치", "위도", "경도", "시설형태", "설치 주체"));

		// ===== 세종특별자치시 =====
		// ★ 확인 필요 : 상세기능 이름, 페이지 변수, 응답 항목 이름 (활용가이드 docx 에 있음)
		list.add(new ApiSource("SEJONG", "세종시",
				"https://apis.data.go.kr/5690000/sjSmokingAreaLocation/sj_00001180?serviceKey=" + DATA_GO_KEY + "&type=json",
				"pageIndex", "pageUnit",
				"nm", "roadNmAddr", "la", "lo", null, "mngInstNm"));
		
		// ===== 서울시 (CSV, 좌표 없음 → 주소로 좌표 찾기) =====
		list.add(new ApiSource("SEOUL", "서울시", null, null, null,
				"자치구+설치 위치", "=서울특별시+자치구+설치 위치", null, null, "시설형태", "관리"));
		
		// ===== 서울특별시 중랑구 : 좌표 없음 → 주소로 찾기 =====
		list.add(new ApiSource("JUNGNANG", "서울특별시 중랑구",
				"https://api.odcloud.kr/api/15040636/v1/uddi:4250aae2-a50a-4a5d-8d70-9ec4c55a92f3?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"시설명(업소)", "주소", null, null, "업종", null));

		// ===== 서울특별시 양천구 : 좌표, 주소 없음 → 설치 위치로 찾기 =====
		list.add(new ApiSource("YANGCHEON", "서울특별시 양천구",
				"https://api.odcloud.kr/api/15040511/v1/uddi:c88f8999-4362-4eb0-8a69-b8c4dc7e243a?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"자치구+설치 위치", "=서울특별시+자치구+설치 위치", null, null, "시설형태", "설치기관"));

		// ===== 서울특별시 송파구 : 좌표 없음 → 도로명주소로 찾기 =====
		list.add(new ApiSource("SONGPA", "서울특별시 송파구",
				"https://api.odcloud.kr/api/15090343/v1/uddi:7f5d9c71-fdc4-4a83-8c60-fa980eb70465?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"건물명", "도로명주소", null, null, "구분", null));
		// ===== 경상북도 구미시 : 좌표 없음 → 위치로 찾기 =====
		list.add(new ApiSource("GUMI", "경상북도 구미시",
				"https://api.odcloud.kr/api/15033502/v1/uddi:9b80ae02-053c-4e9d-83b0-9f7e241a85db_201903121648?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"시설명", "=구미시+흡연시설 위치", null, null, "시설형태", null));
		// ===== 서울특별시 동대문구 : 좌표 없음 → 설치위치로 찾기 =====
		list.add(new ApiSource("DONGDAEMON", "서울특별시 동대문구",
				"https://api.odcloud.kr/api/15070168/v1/uddi:04b20c76-3628-4095-93bb-8e9523a1241a?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"설치위치", "=서울특별시 동대문구+설치위치", null, null, "시설형태", "설치주체"));
		// ===== 서울특별시 영등포구 : 좌표 있음 =====
		list.add(new ApiSource("YOUNGDEUNGPO", "서울특별시 영등포구",
				"https://api.odcloud.kr/api/15069051/v1/uddi:2653cc01-60d7-4e8b-81f4-80b24a39d8f6?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"설치 위치", "=서울특별시+자치구+설치 위치", "위도", "경도", "시설형태", "설치 주체"));
		// ===== 서울특별시 성북구 : 좌표 없음 → 설치 위치로 찾기 =====
		list.add(new ApiSource("SEONGBUCK", "서울특별시 성북구",
				"https://api.odcloud.kr/api/15103853/v1/uddi:d0bd14d5-4a72-4926-9c7d-d19b9440162f?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"설치 위치", "=서울특별시+자치구+설치 위치", null, null, "시설형태", "설치 주체"));
		// ===== 경기도 수원시 : 좌표 있음 =====
		list.add(new ApiSource("SUWON", "경기도 수원시",
				"https://api.odcloud.kr/api/15099748/v1/uddi:d2478513-a3d1-4a19-98e3-e11116a082ec?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"흡연부스명", "소재지도로명주소|소재지지번주소", "위도", "경도", null, "운영기관"));
		// ===== 인천광역시 서구 : 좌표 있음 =====
		list.add(new ApiSource("INCHEON", "인천광역시 서구",
				"https://api.odcloud.kr/api/15029136/v1/uddi:c9e96d93-2210-4ffc-9d4b-fe2eee897053?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"흡연구역명", "소재지도로명주소|소재지지번주소", "위도", "경도", "흡연구역구분", "관리기관명"));
		// ===== 서울특별시 노원구 : 좌표 있음 =====
		list.add(new ApiSource("NOWON", "서울특별시 노원구",
				"https://api.odcloud.kr/api/15078097/v1/uddi:10ace172-6ef1-442c-807e-8c921a8cf1cc?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"위치", "=서울특별시 노원구+위치", "위도", "경도", "구분", "설치주체"));
		// ===== 울산광역시 남구 : 좌표 있음, 이름 없음 → 좌표로 생성 =====
		list.add(new ApiSource("ULSAN", "울산광역시 남구",
				"https://api.odcloud.kr/api/15029166/v1/uddi:49df932c-267d-43f8-9903-c6a79c064595_202002101621?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				null, "소재지도로명주소", "위도", "경도", "구분", "설치주체"));
		// ===== 서울특별시 동작구 : 좌표 있음 =====
		list.add(new ApiSource("DONGJACK", "서울특별시 동작구",
				"https://api.odcloud.kr/api/15049031/v1/uddi:e7951826-b5d7-400d-9568-868551827caa?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"장 소", "주소", "위도", "경도", "구 분", "관리부서"));
		// ===== 경상북도 성주군 : 좌표 없음 → 주소로 찾기 =====
		list.add(new ApiSource("SEONGJU", "경상북도 성주군",
				"https://api.odcloud.kr/api/15031246/v1/uddi:835aef56-0ad5-41d8-b67e-b8d2f00a715b_201909031019?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"시설명", "주소", null, null, null, null));
		// ===== 서울특별시 관악구 : 좌표 없음 → 설치 위치로 찾기 =====
		list.add(new ApiSource("GWANACK", "서울특별시 관악구",
				"https://api.odcloud.kr/api/15040591/v1/uddi:791ae7bc-2af8-47bf-842c-983794b85481?returnType=JSON&serviceKey=" + DATA_GO_KEY,
				"page", "perPage",
				"설치 위치", "=서울특별시+자치구+설치 위치", null, null, "구분", "설치주체"));
		// ↓ 새 지역은 여기에 한 줄씩 추가 ↓
		// 개인프로젝트로 흡연구역 지도를 만들고 있습니다.
		return list;
	}

	// 코드로 지역 하나 찾기 (한 지역만 최신화할 때)
	public static ApiSource find(String code) {
		for (ApiSource s : getList()) {
			if (s.code.equals(code)) return s;
		}
		return null;
	}
}