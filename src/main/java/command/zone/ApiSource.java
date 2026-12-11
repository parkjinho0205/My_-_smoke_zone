package command.zone;

public class ApiSource {
	public String code;        // 고유값 앞글자 (영문 대문자, 지역마다 달라야 함) 예) ANYANG
	public String label;       // 알림창에 보일 이름 예) 안양시
	public String url;         // 요청 주소 (인증키 등 고정 값까지 포함)
	public String pageParam;   // 페이지 번호 변수 이름 예) pageNo
	public String sizeParam;   // 한 번에 받을 개수 변수 이름 예) numOfRows
	public String nameKey;     // 흡연구역명 항목 (없으면 null → 좌표로 이름 생성)
	public String addrKey;     // 주소 항목 (없으면 null → 좌표로 주소 생성)
	public String latKey;      // 위도 항목 (필수)
	public String lngKey;      // 경도 항목 (필수)
	public String typeKey;     // 구분 항목 (없으면 null)
	public String managerKey;  // 관리기관 항목 (없으면 null)

	public ApiSource(String code, String label, String url, String pageParam, String sizeParam,
			String nameKey, String addrKey, String latKey, String lngKey, String typeKey, String managerKey) {
		this.code = code;
		this.label = label;
		this.url = url;
		this.pageParam = pageParam;
		this.sizeParam = sizeParam;
		this.nameKey = nameKey;
		this.addrKey = addrKey;
		this.latKey = latKey;
		this.lngKey = lngKey;
		this.typeKey = typeKey;
		this.managerKey = managerKey;
	}
}