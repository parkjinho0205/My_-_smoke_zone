package dto;

public class CmtDto {
	private String no, board_no, member_id, member_name, coment, reg_date, update_date;

	public CmtDto(String no, String board_no, String member_id, String coment) {
		super();
		this.no = no;
		this.board_no = board_no;
		this.member_id = member_id;
		this.coment = coment;
	}

	public void setBoard_no(String board_no) {
		this.board_no = board_no;
	}

	public void setMember_id(String member_id) {
		this.member_id = member_id;
	}

	public void setUpdate_date(String update_date) {
		this.update_date = update_date;
	}

	public CmtDto(String no, String member_id, String member_name, String coment, String reg_date) {
		super();
		this.no = no;
		this.member_id = member_id;
		this.member_name = member_name;
		this.coment = coment;
		this.reg_date = reg_date;
	}

	public String getMember_name() {
		return member_name;
	}

	public void setNo(String no) {
		this.no = no;
	}

	public void setMember_name(String member_name) {
		this.member_name = member_name;
	}

	public void setComent(String coment) {
		this.coment = coment;
	}

	public void setReg_date(String reg_date) {
		this.reg_date = reg_date;
	}

	public String getNo() {
		return no;
	}

	public String getBoard_no() {
		return board_no;
	}

	public String getMember_id() {
		return member_id;
	}

	public String getComent() {
		return coment;
	}

	public String getReg_date() {
		return reg_date;
	}

	public String getUpdate_date() {
		return update_date;
	}
	
	
	
}
