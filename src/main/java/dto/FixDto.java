package dto;

public class FixDto {
	private String no, zone_no, zone_name, member_id, member_name, fix_type, title, content, photo, status, answer, proc_id, proc_date, reg_date, update_date;

	public String getNo() {
		return no;
	}

	public String getZone_name() {
		return zone_name;
	}

	public String getZone_no() {
		return zone_no;
	}

	public String getMember_id() {
		return member_id;
	}

	public String getMember_name() {
		return member_name;
	}

	public String getFix_type() {
		return fix_type;
	}

	public String getTitle() {
		return title;
	}

	public String getContent() {
		return content;
	}

	public String getPhoto() {
		return photo;
	}

	public String getStatus() {
		return status;
	}

	public String getAnswer() {
		return answer;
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
	// 목록용
	public FixDto(String no, String fix_type, String title, String zone_name,
			String member_name, String reg_date, String status) {
		this.no = no;
		this.fix_type = fix_type;
		this.title = title;
		this.zone_name = zone_name;
		this.member_name = member_name;
		this.reg_date = reg_date;
		this.status = status;
	}
	// 저장용
	public FixDto(String no, String zone_no, String member_id, String fix_type,
			String title, String content, String photo, String empty) {
		this.no = no;
		this.zone_no = zone_no;
		this.member_id = member_id;
		this.fix_type = fix_type;
		this.title = title;
		this.content = content;
		this.photo = photo;
	}
	private String zone_addr, zone_lat, zone_lng, zone_status;

	// 상세용
	public FixDto(String no, String zone_no, String member_id, String fix_type, String title,
			String content, String photo, String status, String answer, String reg_date) {
		this.no = no;
		this.zone_no = zone_no;
		this.member_id = member_id;
		this.fix_type = fix_type;
		this.title = title;
		this.content = content;
		this.photo = photo;
		this.status = status;
		this.answer = answer;
		this.reg_date = reg_date;
	}

	// 이전글, 다음글용
	public FixDto(String no, String title) {
		this.no = no;
		this.title = title;
	}

	public String getZone_addr() { return zone_addr; }
	public void setZone_addr(String zone_addr) { this.zone_addr = zone_addr; }
	public String getZone_lat() { return zone_lat; }
	public void setZone_lat(String zone_lat) { this.zone_lat = zone_lat; }
	public String getZone_lng() { return zone_lng; }
	public void setZone_lng(String zone_lng) { this.zone_lng = zone_lng; }
	public String getZone_status() { return zone_status; }
	public void setZone_status(String zone_status) { this.zone_status = zone_status; }
	public void setZone_name(String zone_name) { this.zone_name = zone_name; }
	public void setMember_name(String member_name) { this.member_name = member_name; }
}
