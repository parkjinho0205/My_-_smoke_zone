package dto;

public class ZoneDto {
	private String no, name, address, latitude, longitude, zone_type, manager, source, source_id, reg_date;
	private String description, status, edit_date;
	private String avg_rating, review_cnt;
	private String photo1, photo2, photo3;

	public ZoneDto(String no, String name, String address, String latitude, String longitude,
			String zone_type, String manager, String source, String source_id, String reg_date) {
		this.no = no;
		this.name = name;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.zone_type = zone_type;
		this.manager = manager;
		this.source = source;
		this.source_id = source_id;
		this.reg_date = reg_date;
	}

	public String getPhoto1() { return photo1; }
	public void setPhoto1(String photo1) { this.photo1 = photo1; }
	public String getPhoto2() { return photo2; }
	public void setPhoto2(String photo2) { this.photo2 = photo2; }
	public String getPhoto3() { return photo3; }
	public void setPhoto3(String photo3) { this.photo3 = photo3; }

	public ZoneDto(String no, String name, String address, String latitude, String longitude, String zone_type,
			String description,	String reg_date) {
		super();
		this.no = no;
		this.name = name;
		this.address = address;
		this.latitude = latitude;
		this.longitude = longitude;
		this.zone_type = zone_type;
		this.description = description;
		this.reg_date = reg_date;
	}



	public String getAvg_rating() { return avg_rating; }
	public void setAvg_rating(String avg_rating) { this.avg_rating = avg_rating; }
	public String getReview_cnt() { return review_cnt; }
	public void setReview_cnt(String review_cnt) { this.review_cnt = review_cnt; }

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getEdit_date() { return edit_date; }
	public void setEdit_date(String edit_date) { this.edit_date = edit_date; }
	public String getNo() { return no; }
	public String getName() { return name; }
	public String getAddress() { return address; }
	public String getLatitude() { return latitude; }
	public String getLongitude() { return longitude; }
	public String getZone_type() { return zone_type; }
	public String getManager() { return manager; }
	public String getSource() { return source; }
	public String getSource_id() { return source_id; }
	public String getReg_date() { return reg_date; }
}