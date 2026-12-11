package dto;

public class ReportDto {
	private String no, member_id, member_name, zone_name, zone_type, address, latitude, longitude,
			content, photo1, photo2, photo3, status, reject_reason, zone_no, proc_id, proc_date, reg_date, update_date;

	public String getNo() {
		return no;
	}

	public String getMember_id() {
		return member_id;
	}

	public String getMember_name() {
		return member_name;
	}

	public String getZone_name() {
		return zone_name;
	}

	public String getZone_type() {
		return zone_type;
	}

	public String getAddress() {
		return address;
	}

	public String getLatitude() {
		return latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public String getContent() {
		return content;
	}

	public String getPhoto1() {
		return photo1;
	}

	public String getPhoto2() {
		return photo2;
	}

	public String getPhoto3() {
		return photo3;
	}

	public String getStatus() {
		return status;
	}

	public String getReject_reason() {
		return reject_reason;
	}

	public String getZone_no() {
		return zone_no;
	}

	public String getProc_id() {
		return proc_id;
	}

	public String getProc_date() {
		return proc_date;
	}

	public String getReg_date() {
		return reg_date;
	}

	public String getUpdate_date() {
		return update_date;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public void setMember_name(String member_name) {
		this.member_name = member_name;
	}

	public void setZone_name(String zone_name) {
		this.zone_name = zone_name;
	}

	public void setZone_type(String zone_type) {
		this.zone_type = zone_type;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setPhoto1(String photo1) {
		this.photo1 = photo1;
	}

	public void setPhoto2(String photo2) {
		this.photo2 = photo2;
	}

	public void setPhoto3(String photo3) {
		this.photo3 = photo3;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setReject_reason(String reject_reason) {
		this.reject_reason = reject_reason;
	}

	public void setZone_no(String zone_no) {
		this.zone_no = zone_no;
	}

	public void setProc_id(String proc_id) {
		this.proc_id = proc_id;
	}

	public void setProc_date(String proc_date) {
		this.proc_date = proc_date;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}

	public void setUpdate_date(String update_date) {
		this.update_date = update_date;
	}
	
	
	//제보 작성
	public ReportDto(String no, String member_id, String zone_name, String zone_type, String address, String latitude,
			String longitude, String content, String photo1, String photo2, String photo3) {
		this.no = no;
		this.member_id = member_id;
		this.zone_name = zone_name;
		this.zone_type = zone_type;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.content = content;
		this.photo1 = photo1;
		this.photo2 = photo2;
		this.photo3 = photo3;
	}
	
	//리스트
	public ReportDto(String no, String member_name, String zone_name, String zone_type, String photo1,
			String status, String reg_date) {
		this.no = no;
		this.member_name = member_name;
		this.zone_name = zone_name;
		this.zone_type = zone_type;
		this.photo1 = photo1;
		this.status = status;
		this.reg_date = reg_date;
	}
	//뷰
	public ReportDto(String no, String member_id, String member_name, String zone_name, String zone_type, String address, String latitude,
			String longitude, String content, String photo1, String photo2, String photo3, String status,
			String reject_reason, String reg_date) {
		this.no = no;
		this.member_id = member_id;
		this.member_name = member_name;
		this.zone_name = zone_name;
		this.zone_type = zone_type;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.content = content;
		this.photo1 = photo1;
		this.photo2 = photo2;
		this.photo3 = photo3;
		this.status = status;
		this.reject_reason = reject_reason;
		this.reg_date = reg_date;
	}
	//이전글 다음글
	public ReportDto(String no, String zone_name) {
		super();
		this.no = no;
		this.zone_name = zone_name;
	}
	
	
	//존으로 정보 보낼때 쓰는 놈
	public ReportDto(String no, String member_id, String zone_name, String zone_type, String address, String latitude, String longitude,
			String content) {
		this.no = no;
		this.member_id = member_id;
		this.zone_name = zone_name;
		this.zone_type = zone_type;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.content = content;
	}
	
	//업데이트용
	public ReportDto(String zone_name, String zone_type, String address, String latitude, String longitude,
			String content, String photo1, String photo2, String photo3, String update_date) {
		super();
		this.zone_name = zone_name;
		this.zone_type = zone_type;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.content = content;
		this.photo1 = photo1;
		this.photo2 = photo2;
		this.photo3 = photo3;
		this.update_date = update_date;
	}
	
	
}
