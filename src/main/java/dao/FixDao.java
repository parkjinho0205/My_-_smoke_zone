package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.FixDto;

public class FixDao {
	private FixDao() {};
	private static FixDao dao = new FixDao() {};
	public static FixDao getDao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	// 신고 목록 : 검색 결과 개수
	public int getFixCount(String col, String search, String status) {
		int count = 0;
		String sql = "select count(*) "
				+ "from my_박진호_smokezone_fix p, my_박진호_smokezone_zone z "
				+ "where p.zone_no = z.no and nvl(" + col + ", ' ') like ?";
		if (!status.equals("")) sql += " and p.status = ?";

		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			if (!status.equals("")) ps.setString(2, status);
			rs = ps.executeQuery();
			if (rs.next()) count = rs.getInt(1);
		} catch (Exception e) {
			System.out.println("getFixCount 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return count;
	}

	// 신고 목록 : start ~ end 번째 줄만 (최신순)
	public List<FixDto> getFixList(String col, String search, String status, int start, int end) {
		ArrayList<FixDto> list = new ArrayList<FixDto>();
		String sql = "select * from ("
				+ " select rownum as rnum, a.* from ("
				+ "  select p.no, p.fix_type, p.title, p.status,"
				+ "         to_char(p.reg_date, 'yyyy-MM-dd') as reg_date,"
				+ "         z.name as zone_name, m.name as member_name"
				+ "  from my_박진호_smokezone_fix p, my_박진호_smokezone_zone z, my_박진호_smokezone_member m"
				+ "  where p.zone_no = z.no and p.member_id = m.id"
				+ "    and nvl(" + col + ", ' ') like ?"
				+ (status.equals("") ? "" : " and p.status = ?")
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
				String fix_type    = rs.getString("fix_type");
				String title       = rs.getString("title");
				String zone_name   = rs.getString("zone_name");
				String member_name = rs.getString("member_name");
				String reg_date    = rs.getString("reg_date");
				String status_     = rs.getString("status");

				FixDto dto = new FixDto(no, fix_type, title, zone_name, member_name, reg_date, status_);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getFixList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	// 다음 신고 번호 : F000001
	public String getFixNo() {
		String no = "";
		String sql = "select 'F' || lpad(nvl(max(to_number(substr(no, 2))), 0) + 1, 6, '0') as no "
				+ "from my_박진호_smokezone_fix";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			if (rs.next()) no = rs.getString("no");
		} catch (Exception e) {
			System.out.println("getFixNo 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return no;
	}

	// 신고 저장
	public int fixSave(FixDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_fix "
				+ "(no, zone_no, member_id, fix_type, title, content, photo, reg_date) "
				+ "values (?, ?, ?, ?, ?, ?, ?, sysdate)";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getZone_no());
			ps.setString(3, dto.getMember_id());
			ps.setString(4, dto.getFix_type());
			ps.setString(5, dto.getTitle());
			ps.setString(6, dto.getContent());
			ps.setString(7, dto.getPhoto());
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("fixSave 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	// 신고 상세 : 신고 + 대상 구역 + 작성자 이름
	public FixDto getFixView(String no) {
		FixDto dto = null;
		String sql = "select p.no, p.zone_no, p.member_id, p.fix_type, p.title, p.content, p.photo,"
				+ "       p.status, p.answer, to_char(p.reg_date, 'yyyy-MM-dd hh24:mi') as reg_date,"
				+ "       m.name as member_name,"
				+ "       z.name as zone_name, z.address as zone_addr, z.latitude, z.longitude, z.status as zone_status"
				+ " from my_박진호_smokezone_fix p, my_박진호_smokezone_member m, my_박진호_smokezone_zone z"
				+ " where p.member_id = m.id and p.zone_no = z.no and p.no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if (rs.next()) {
				String f_no      = rs.getString("no");
				String zone_no   = rs.getString("zone_no");
				String member_id = rs.getString("member_id");
				String fix_type  = rs.getString("fix_type");
				String title     = rs.getString("title");
				String content   = rs.getString("content");
				String photo     = rs.getString("photo");
				String status    = rs.getString("status");
				String answer    = rs.getString("answer");
				String reg_date  = rs.getString("reg_date");

				dto = new FixDto(f_no, zone_no, member_id, fix_type, title, content, photo, status, answer, reg_date);
				dto.setMember_name(rs.getString("member_name"));
				dto.setZone_name(rs.getString("zone_name"));
				dto.setZone_addr(rs.getString("zone_addr"));
				dto.setZone_lat(rs.getString("latitude"));
				dto.setZone_lng(rs.getString("longitude"));
				dto.setZone_status(rs.getString("zone_status"));
			}
		} catch (Exception e) {
			System.out.println("getFixView 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}

	// 이전글 (번호가 하나 작은 글)
	public FixDto getFixPrev(String no) {
		return getFixNear(no, "select no, title from my_박진호_smokezone_fix "
				+ "where no = (select max(no) from my_박진호_smokezone_fix where no < ?)");
	}

	// 다음글 (번호가 하나 큰 글)
	public FixDto getFixNext(String no) {
		return getFixNear(no, "select no, title from my_박진호_smokezone_fix "
				+ "where no = (select min(no) from my_박진호_smokezone_fix where no > ?)");
	}

	private FixDto getFixNear(String no, String sql) {
		FixDto dto = null;
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if (rs.next()) {
				String n_no    = rs.getString("no");
				String n_title = rs.getString("title");
				dto = new FixDto(n_no, n_title);
			}
		} catch (Exception e) {
			System.out.println("getFixNear 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}

	// 관리자 처리 : 완료(ok) / 반려(no)
	public int fixStatus(String no, String status, String answer, String adminId) {
		int result = 0;
		String sql = "update my_박진호_smokezone_fix "
				+ "set status = ?, answer = ?, proc_id = ?, proc_date = sysdate "
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, status);
			ps.setString(2, answer);
			ps.setString(3, adminId);
			ps.setString(4, no);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("fixStatus 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 삭제
	public int fixDelete(String no) {
		int result = 0;
		String sql = "delete from my_박진호_smokezone_fix where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("fixDelete 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	// 관리자 : 대기 중인 신고 (오래된 순)
	public List<FixDto> getWaitFixList() {
		ArrayList<FixDto> list = new ArrayList<FixDto>();
		String sql = "select p.no, p.fix_type, p.title, p.status,"
				+ "       to_char(p.reg_date, 'yyyy-MM-dd') as reg_date,"
				+ "       z.name as zone_name, m.name as member_name"
				+ " from my_박진호_smokezone_fix p, my_박진호_smokezone_zone z, my_박진호_smokezone_member m"
				+ " where p.zone_no = z.no and p.member_id = m.id and p.status = 'wait'"
				+ " order by p.no";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no          = rs.getString("no");
				String fix_type    = rs.getString("fix_type");
				String title       = rs.getString("title");
				String zone_name   = rs.getString("zone_name");
				String member_name = rs.getString("member_name");
				String reg_date    = rs.getString("reg_date");
				String status      = rs.getString("status");

				FixDto dto = new FixDto(no, fix_type, title, zone_name, member_name, reg_date, status);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getWaitFixList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
}
