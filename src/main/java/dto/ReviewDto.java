package dto;

public class ReviewDto {
	private String no, zone_no, zone_name, member_id, member_name, rating, content, reg_date, update_date;

	public ReviewDto(String no, String rating, String content, String update_date) {
		super();
		this.no = no;
		this.rating = rating;
		this.content = content;
		this.update_date = update_date;
	}

	public String getNo() {
		return no;
	}

	public String getZone_no() {
		return zone_no;
	}

	public String getZone_name() {
		return zone_name;
	}

	public String getMember_id() {
		return member_id;
	}

	public String getMember_name() {
		return member_name;
	}

	public String getRating() {
		return rating;
	}

	public String getContent() {
		return content;
	}

	public String getReg_date() {
		return reg_date;
	}

	public String getUpdate_date() {
		return update_date;
	}

	public ReviewDto(String no, String zone_no, String member_id, String rating, String content) {
		this.no = no;
		this.zone_no = zone_no;
		this.member_id = member_id;
		this.rating = rating;
		this.content = content;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public void setZone_no(String zone_no) {
		this.zone_no = zone_no;
	}

	public void setZone_name(String zone_name) {
		this.zone_name = zone_name;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public void setMember_name(String member_name) {
		this.member_name = member_name;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}

	public void setUpdate_date(String update_date) {
		this.update_date = update_date;
	}

	public ReviewDto(String no, String zone_no, String zone_name, String member_id, String member_name, String rating,
			String content, String reg_date, String update_date) {
		super();
		this.no = no;
		this.zone_no = zone_no;
		this.zone_name = zone_name;
		this.member_id = member_id;
		this.member_name = member_name;
		this.rating = rating;
		this.content = content;
		this.reg_date = reg_date;
		this.update_date = update_date;
	}
	

	
	
}
