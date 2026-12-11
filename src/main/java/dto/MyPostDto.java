package dto;

public class MyPostDto {
	private String board, ctrl, no, title, reg_date, hit;

	public MyPostDto(String board, String ctrl, String no, String title, String reg_date, String hit) {
		this.board = board;
		this.ctrl = ctrl;
		this.no = no;
		this.title = title;
		this.reg_date = reg_date;
		this.hit = hit;
	}

	public String getBoard() { return board; }
	public String getCtrl() { return ctrl; }
	public String getNo() { return no; }
	public String getTitle() { return title; }
	public String getReg_date() { return reg_date; }
	public String getHit() { return hit; }
}