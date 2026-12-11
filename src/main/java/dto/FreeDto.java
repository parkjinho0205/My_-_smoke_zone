package dto;

public class FreeDto {
	private String no, member_id, member_name, title, content, attach, hit, reg_date, update_date;

	private String cmt_cnt;

	public String getCmt_cnt() { return cmt_cnt; }
	public void setCmt_cnt(String cmt_cnt) { this.cmt_cnt = cmt_cnt; }
	public String getMember_name() {
		return member_name;
	}

	public FreeDto(String no, String title) {
		super();
		this.no = no;
		this.title = title;
	}

	public void setMember_name(String member_name) {
		this.member_name = member_name;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public FreeDto(String no, String member_name, String title, String attach, String hit, String reg_date) {
		super();
		this.no = no;
		this.member_name = member_name;
		this.title = title;
		this.attach = attach;
		this.hit = hit;
		this.reg_date = reg_date;
	}

	public FreeDto(String no, String member_name, String title, String content, String attach, String hit,
			String reg_date, String update_date) {
		super();
		this.no = no;
		this.member_name = member_name;
		this.title = title;
		this.content = content;
		this.attach = attach;
		this.hit = hit;
		this.reg_date = reg_date;
		this.update_date = update_date;
	}

	public FreeDto(String no, String member_id, String title, String content, String attach) {
		this.no = no;
		this.member_id = member_id;
		this.title = title;
		this.content = content;
		this.attach = attach;
	}

	public String getNo() {
		return no;
	}

	public String getMember_id() {
		return member_id;
	}

	public String getContent() {
		return content;
	}

	public String getAttach() {
		return attach;
	}

	public String getReg_date() {
		return reg_date;
	}

	public String getUpdate_date() {
		return update_date;
	}

	public String getHit() {
		return hit;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setAttach(String attach) {
		this.attach = attach;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}

	public void setUpdate_date(String update_date) {
		this.update_date = update_date;
	}

	public void setHit(String hit) {
		this.hit = hit;
	}
	
	
}
