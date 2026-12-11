package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.ReportDto;

public class ReportDao {
	private ReportDao () {};
	private static ReportDao dao = new ReportDao();
	public static ReportDao getdao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	//글 번호 자동 생성
	public String getReportNo() {
		String no ="";
		String sql = "select max(no) as no\r\n"
				+ "from my_박진호_smokezone_report";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				no = rs.getString("no"); //RV000
				if (no == null) no = "RP000";
				no = no.substring(2);	 //000
				int num = Integer.parseInt(no) + 1; //0 + 1
				DecimalFormat df = new DecimalFormat("RP000");
				no = df.format(num); // RP001
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getReportNo 오류 "+sql);
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return no;
	}
	
	//제보 작성
	public int getReportSave(ReportDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_report\r\n"
				+ "(no, member_id, zone_name, zone_type, address, latitude, longitude, content, photo1, photo2, photo3)\r\n"
				+ "values\r\n"
				+ "(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getMember_id());
			ps.setString(3, dto.getZone_name());
			ps.setString(4, dto.getZone_type());
			ps.setString(5, dto.getAddress());
			ps.setString(6, dto.getLatitude());
			ps.setString(7, dto.getLongitude());
			ps.setString(8, dto.getContent());
			ps.setString(9, dto.getPhoto1());
			ps.setString(10, dto.getPhoto2());
			ps.setString(11, dto.getPhoto3());
			
			result = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getReportSave 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	// 제보 목록 : 검색 결과 개수
	public int getReportCount(String select, String search, String status) {
		int count = 0;
		String sql = "select count(*) from my_박진호_smokezone_report "
				+ "where nvl(" + select + ", ' ') like ?";
		if (!status.equals("")) sql += " and status = ?";   // 처리상태를 골랐을 때만

		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			if (!status.equals("")) ps.setString(2, status);
			rs = ps.executeQuery();
			if (rs.next()) count = rs.getInt(1);
		} catch (Exception e) {
			System.out.println("getReportCount 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return count;
	}
	// 제보 목록 : start ~ end 번째 줄만 (최신순)
	public List<ReportDto> getReportList(String select, String search, String status, int start, int end) {
		ArrayList<ReportDto> list = new ArrayList<ReportDto>();
		String sql = "select * from ("
				+ " select rownum as rnum, a.* from ("
				+ "  select p.no, p.zone_name, p.zone_type, p.photo1, p.status,"
				+ "         to_char(p.reg_date, 'yyyy-MM-dd') as reg_date, m.name as member_name"
				+ "  from my_박진호_smokezone_report p, my_박진호_smokezone_member m"
				+ "  where p.member_id = m.id and nvl(p." + select + ", ' ') like ?"
				+ 	(status.equals("") ? "" : " and p.status = ?")
				+ "  order by p.no desc"
				+ " ) a"
				+ ") where rnum between ? and ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			int i = 1;
			ps.setString(i++, "%" + search + "%");
			if (!status.equals("")) ps.setString(i++, status);
			ps.setInt(i++, start);
			ps.setInt(i++, end);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no          = rs.getString("no");
				String zone_name   = rs.getString("zone_name");
				String zone_type   = rs.getString("zone_type");
				String photo1      = rs.getString("photo1");
				status			   = rs.getString("status");
				String reg_date    = rs.getString("reg_date");
				String member_name = rs.getString("member_name");

				ReportDto dto = new ReportDto(no, member_name, zone_name, zone_type, photo1, status, reg_date);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getReportList 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	
	//상세 보기
	public ReportDto reportView(String no) {
		ReportDto dto = null;
		String sql = "select p.no, m.name as member_name, p.member_id, p.zone_name, \r\n"
				+ "              p.zone_type, p.address, p.latitude, p.longitude, \r\n"
				+ "              p.content, p.photo1, p.photo2, p.photo3,\r\n"
				+ "              p.status, p.reject_reason, to_char(p.reg_date, 'yyyy-MM-dd hh24:mi') as reg_date\r\n"
				+ "from my_박진호_smokezone_report p, my_박진호_smokezone_member m\r\n"
				+ "where p.member_id = m.id\r\n"
				+ "and p.no = ? ";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				String member_name = rs.getString("member_name");
				String member_id = rs.getString("member_id");
				String zone_name = rs.getString("zone_name");
				String zone_type = rs.getString("zone_type");
				String address = rs.getString("address");
				String latitude = rs.getString("latitude");
				String longitude = rs.getString("longitude");
				String content = rs.getString("content");
				String photo1 = rs.getString("photo1");
				String photo2 = rs.getString("photo2");
				String photo3 = rs.getString("photo3");
				String status = rs.getString("status");
				String reject_reason = rs.getString("reject_reason");
				String reg_date = rs.getString("reg_date");
				
				dto = new ReportDto(no, member_id, member_name, zone_name, zone_type, address, latitude, longitude, 
						content, photo1, photo2, photo3, status, reject_reason, reg_date);
						
			}
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reportView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return dto;
	}
	
	
	//이전글
	public ReportDto reportPreView(String no) {
		ReportDto dto =null;
		String sql = "select p1.no, p2.zone_name\r\n"
				+ "from (\r\n"
				+ "    select max(no) as no\r\n"
				+ "    from my_박진호_smokezone_report\r\n"
				+ "    where no < ? ) p1, my_박진호_smokezone_report p2\r\n"
				+ "where p1.no = p2.no ";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				no = rs.getString("no");
				String zone_name = rs.getString("zone_name");
				
				dto = new ReportDto(no, zone_name);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reportPreView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
	//다음글
	public ReportDto reportNextView(String no) {
		ReportDto dto =null;
		String sql = "select p1.no, p2.zone_name\r\n"
				+ "from (\r\n"
				+ "    select min(no) as no\r\n"
				+ "    from my_박진호_smokezone_report\r\n"
				+ "    where no > ? ) p1, my_박진호_smokezone_report p2\r\n"
				+ "where p1.no = p2.no ";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				no = rs.getString("no");
				String zone_name = rs.getString("zone_name");
				
				dto = new ReportDto(no, zone_name);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reportNextView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
	
	//승인, 반려 처리
	public int reportStatus(String no, String status, String reject) {
		int result = 0;
		String sql = "update my_박진호_smokezone_report\r\n"
				+ "set status = ? , reject_reason = ?\r\n"
				+ "where no= ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, status);
			ps.setString(2, reject);
			ps.setString(3, no);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("reportStatus 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	//zone에 등록할때 사용하는 정보가져오는 메소드
	public ReportDto getReportInfo(String no) {
		ReportDto dto = null;
		String sql = "select member_id,zone_name, zone_type, address, latitude, longitude, content\r\n"
				+ "from my_박진호_smokezone_report\r\n"
				+ "where no = ? ";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				String member_id = rs.getString("member_id");
				String zone_name = rs.getString("zone_name");
				String zone_type = rs.getString("zone_type");
				String address = rs.getString("address");
				String latitude = rs.getString("latitude");
				String longitude = rs.getString("longitude");
				String content = rs.getString("content");
				
				dto = new ReportDto(no, member_id, zone_name, zone_type, address, latitude, longitude, content);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getReportInfo 오류 : "+ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return dto;
	}
	
	
	//존이랑 연결
	public int getReportApprove(String no, String zone_no, String proc_id, String proc_date) {
		int a =0;
		String sql = "update my_박진호_smokezone_report\r\n"
				+ "set zone_no = ? , proc_id = ? , proc_date = to_date( ?, 'yyyy-MM-dd hh24:mi:ss')\r\n"
				+ "where no= ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, zone_no);
			ps.setString(2, proc_id);
			ps.setString(3, proc_date);
			ps.setString(4, no);
			
			a = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("getReportApprove 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return a;
	}
	
	
	//업데이트
	public int getUpdate(String no, ReportDto dto) {
		int result =0;
		String sql = "update my_박진호_smokezone_report\r\n"
				+ "set zone_name = ? , zone_type = ? , address = ? , latitude = ? , longitude = ? , \r\n"
				+ "        content = ? , photo1 = ? , photo2 = ?, photo3 = ? , update_date = to_date( ? , 'yyyy-MM-dd hh24:mi:ss')\r\n"
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getZone_name());
			ps.setString(2, dto.getZone_type());
			ps.setString(3, dto.getAddress());
			ps.setString(4, dto.getLatitude());
			ps.setString(5, dto.getLongitude());
			ps.setString(6, dto.getContent());
			ps.setString(7, dto.getPhoto1());
			ps.setString(8, dto.getPhoto2());
			ps.setString(9, dto.getPhoto3());
			ps.setString(9, dto.getPhoto3());
			ps.setString(10, dto.getUpdate_date());
			ps.setString(11, no);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("getUpdate 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	
	//삭제
	public int reportDelete(String no) {
		int result = 0;
		String sql = "delete my_박진호_smokezone_report\r\n"
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			result = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reportDelete 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	// 관리자 : 대기 중인 제보 (오래된 순)
	public List<ReportDto> getWaitReportList() {
		ArrayList<ReportDto> list = new ArrayList<ReportDto>();
		String sql = "select p.no, p.zone_name, p.zone_type, p.photo1, p.status,"
				+ "       to_char(p.reg_date, 'yyyy-MM-dd') as reg_date, m.name as member_name"
				+ " from my_박진호_smokezone_report p, my_박진호_smokezone_member m"
				+ " where p.member_id = m.id and p.status = 'wait'"
				+ " order by p.no";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no          = rs.getString("no");
				String name        = rs.getString("zone_name");
				String zone_type   = rs.getString("zone_type");
				String photo1      = rs.getString("photo1");
				String status      = rs.getString("status");
				String reg_date    = rs.getString("reg_date");
				String member_name = rs.getString("member_name");

				ReportDto dto = new ReportDto(no, member_name, name, zone_type, photo1, status, reg_date);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getWaitReportList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
}
