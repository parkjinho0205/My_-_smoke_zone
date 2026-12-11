package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.FreeDto;
import dto.ReportDto;

public class FreeDao {
	private FreeDao () {}
	private static FreeDao dao = new FreeDao();
	public static FreeDao getDao () {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	//글 번호 자동 생성
	public String getFreeNo() {
		String no ="";
		String sql = "select max(no) as no\r\n"
				+ "from my_박진호_smokezone_free";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				no = rs.getString("no"); //F000
				if (no == null) no = "F000";
				no = no.substring(1);	 //000
				int num = Integer.parseInt(no) + 1; //0 + 1
				DecimalFormat df = new DecimalFormat("F000");
				no = df.format(num); // F001
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getReportNo 오류 "+sql);
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return no;
	}
	
	
	//자유글 작성
	public int getFreeWrite(FreeDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_free\r\n"
				+ "(no, member_id, title, content, attach)\r\n"
				+ "values \r\n"
				+ "(?, ?, ?, ?, ?)";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getMember_id());
			ps.setString(3, dto.getTitle());
			ps.setString(4, dto.getContent());
			ps.setString(5, dto.getAttach());
			
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getFreeWrite 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	// 자유 목록 : 검색 결과 개수
	public int getFreeCount(String select, String search) {
		int count = 0;
		String sql = "select count(*) from my_박진호_smokezone_free "
				+ "where nvl(" + select + ", ' ') like ?";

		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			rs = ps.executeQuery();
			if (rs.next()) count = rs.getInt(1);
		} catch (Exception e) {
			System.out.println("getFreeCount 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return count;
	}
	// 제보 목록 : start ~ end 번째 줄만 (최신순)
	public List<FreeDto> getFreeList(String select, String search, int start, int end) {
		ArrayList<FreeDto> list = new ArrayList<FreeDto>();
		String sql = "select * from ("
				+ " select rownum as rnum, a.* from ("
				+ "  select p.no, p.title, p.attach, p.hit,"
				+ "         to_char(p.reg_date, 'yyyy-MM-dd') as reg_date, m.name as member_name,"
				+ "         (select count(*) from my_박진호_smokezone_cmt c where c.board_no = p.no) as cmt_cnt"
				+ "  from my_박진호_smokezone_free p, my_박진호_smokezone_member m"
				+ "  where p.member_id = m.id and nvl(p." + select + ", ' ') like ?"
				+ "  order by p.no desc"
				+ " ) a"
				+ ") where rnum between ? and ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			ps.setInt(2, start);
			ps.setInt(3, end);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no          = rs.getString("no");
				String member_name = rs.getString("member_name");
				String title       = rs.getString("title");
				String attach  	   = rs.getString("attach");
				String hit   	   = rs.getString("hit");
				String reg_date    = rs.getString("reg_date");
				String cmt_cnt = rs.getString("cmt_cnt");
				FreeDto dto = new FreeDto(no, member_name, title, attach, hit, reg_date);
				dto.setCmt_cnt(cmt_cnt);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getFreeList 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}

	//상세 보기
	public FreeDto getFreeView(String no) {
		FreeDto dto = null;
		String sql = "select f.no, m.name as member_name, f.title, f.content, f.attach, f.hit, to_char(f.reg_date, 'yyyy-MM-dd hh24:mi') as reg_date, to_char(f.update_date, 'yyyy-MM-dd hh24:mi') as update_date\r\n"
				+ "from my_박진호_smokezone_free f, my_박진호_smokezone_member m\r\n"
				+ "where f.member_id = m.id\r\n"
				+ "and f.no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				String member_name = rs.getString("member_name");
				String title = rs.getString("title");
				String content = rs.getString("content");
				String attach = rs.getString("attach");
				String hit = rs.getString("hit");
				String reg_date = rs.getString("reg_date");
				String update_date = rs.getString("update_date");
				
				dto = new FreeDto(no, member_name, title, content, attach, hit, reg_date, update_date);
			}
		} catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getFreeView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return dto;
	}

	//조회수 증가
	public void getHitUp(String no) {
		String sql = "update my_박진호_smokezone_free\r\n"
				+ "set hit = hit +1\r\n"
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
		} catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getHitUp 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
	}
	
	//이전글
	public FreeDto freePreView(String no) {
		FreeDto dto =null;
		String sql = "select p1.no, p2.title\r\n"
				+ "from (\r\n"
				+ "    select max(no) as no\r\n"
				+ "    from my_박진호_smokezone_free\r\n"
				+ "    where no < ? ) p1, my_박진호_smokezone_free p2\r\n"
				+ "where p1.no = p2.no ";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				no = rs.getString("no");
				String title = rs.getString("title");
				
				dto = new FreeDto(no, title);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("freePreView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
	//다음글
	public FreeDto freeNextView(String no) {
		FreeDto dto =null;
		String sql = "select p1.no, p2.title\r\n"
				+ "from (\r\n"
				+ "    select min(no) as no\r\n"
				+ "    from my_박진호_smokezone_free\r\n"
				+ "    where no > ? ) p1, my_박진호_smokezone_free p2\r\n"
				+ "where p1.no = p2.no ";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				no = rs.getString("no");
				String title = rs.getString("title");
				
				dto = new FreeDto(no, title);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("freeNextView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
}
