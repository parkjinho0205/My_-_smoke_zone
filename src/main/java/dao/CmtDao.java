package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import common.DBConnection;
import dto.CmtDto;

public class CmtDao {
	private CmtDao() {};
	private static CmtDao dao = new CmtDao() {};
	public static CmtDao getDao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	//글 번호 자동 생성
	public String getCmtNo() {
		String no ="";
		String sql = "select max(no) as no\r\n"
				+ "from my_박진호_smokezone_cmt";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				no = rs.getString("no"); //C0000
				if (no == null) no = "C0000";
				no = no.substring(1);	 //0000
				int num = Integer.parseInt(no) + 1; //0 + 1
				DecimalFormat df = new DecimalFormat("C0000");
				no = df.format(num); // C0001
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getCmtNo 오류 "+sql);
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return no;
	}
	//댓글 작성
	public int cmtWrite(CmtDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_cmt\r\n"
				+ "(no, board_no, member_id, coment)\r\n"
				+ "values\r\n"
				+ "(?, ?, ?, ?)";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getBoard_no());
			ps.setString(3, dto.getMember_id());
			ps.setString(4, dto.getComent());
			
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("cmtwrite 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	//댓글 리스트
	public List<CmtDto> cmtList(String board_no) {
		List<CmtDto> arr = new ArrayList<CmtDto>();
		String sql = "select c.no, c.member_id, m.name as member_name, c.coment, to_char(c.reg_date, 'yyyy-MM-dd hh24:mi') as reg_date\r\n"
				+ "from my_박진호_smokezone_cmt c, my_박진호_smokezone_member m\r\n"
				+ "where c.member_id = m.id\r\n"
				+ "and c.board_no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, board_no);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no = rs.getString("no");
				String member_id = rs.getString("member_id");
				String member_name = rs.getString("member_name");
				String coment = rs.getString("coment");
				String reg_date = rs.getString("reg_date");
				
				CmtDto dto = new CmtDto(no, member_id, member_name, coment, reg_date);
				arr.add(dto);
			}
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("cmtList 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return arr;
	}
	//댓글 수
	public int cmtCount(String no) {
		int result = 0;
		String sql = "select count(*) as count\r\n"
				+ "from my_박진호_smokezone_cmt\r\n"
				+ "where board_no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				result = rs.getInt("count");
			}
		}catch(SQLException  e) {
			e.printStackTrace();
			System.out.println("cmtCount 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
}
