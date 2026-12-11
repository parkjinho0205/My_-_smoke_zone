package dto;

public class MemberDto {

	private String id, name, password, email, mobile, reg_date, update_date, exit_date, manager;

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getPassword() {
		return password;
	}

	public String getEmail() {
		return email;
	}

	public String getMobile() {
		return mobile;
	}

	public String getReg_date() {
		return reg_date;
	}

	public String getUpdate_date() {
		return update_date;
	}

	public String getExit_date() {
		return exit_date;
	}

	public String getManager() {
		return manager;
	}

	public MemberDto(String id, String name, String password, String email, String mobile, String reg_date) {
		this.id = id;
		this.name = name;
		this.password = password;
		this.email = email;
		this.mobile = mobile;
		this.reg_date = reg_date;
	}
	
	
	
}
