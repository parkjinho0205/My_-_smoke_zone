package dao;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import common.DBConnection;
import dto.MemberDto;
import dto.MyPostDto;

public class MemberDao {
	private MemberDao() {}
	private static MemberDao dao = new MemberDao();
	public static MemberDao getDao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps  = null;
	ResultSet rs = null;
	
	//비밀번호 암호화
    public String encryptSHA256(String value) throws NoSuchAlgorithmException{
		String encryptData ="";

		MessageDigest sha = MessageDigest.getInstance("SHA-256");
		sha.update(value.getBytes());

		byte[] digest = sha.digest();
		for (byte element : digest) {
		   encryptData += Integer.toHexString(element &0xFF).toUpperCase();
		}
		return encryptData;
    }
    
    //회원가입
	public int memberSave(MemberDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_member\r\n"
				+ "(id, name, password, email, mobile, reg_date)\r\n"
				+ "values\r\n"
				+ "(?, ?, ?, ?, ?,\r\n"
				+ "to_date(?, 'yyyy-MM-dd hh24:mi:ss') )";
		
		try {
			con = DBConnection.getConnection();
			
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getId());
			ps.setString(2, dto.getName());
			ps.setString(3, dto.getPassword());
			ps.setString(4, dto.getEmail());
			ps.setString(5, dto.getMobile());
			ps.setString(6, dto.getReg_date());
			
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberSave 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	//로그인
	public String memberLogin(String id, String password) {
		String name = "";
		String sql = "select name\r\n"
				+ "from MY_박진호_SMOKEZONE_MEMBER\r\n"
				+ "where id = ? and password= ? ";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, password);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				name = rs.getString("name");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberLogin 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return name;
	}
	
	//관리자 체크
	public String memberManager(String id) {
		String manager = "";
		String sql = "select manager\r\n"
				+ "from MY_박진호_SMOKEZONE_MEMBER\r\n"
				+ "where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				manager = rs.getString("manager");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberManager 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return manager;
	}
	
	//아이디 찾기
	public String memberFindId(String name, String email) {
		String result = "";
		String sql = "select id\r\n"
				+ "from my_박진호_smokezone_member\r\n"
				+ "where name = ? and email = ? ";
		
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, name);
			ps.setString(2, email);
			
			rs = ps.executeQuery();
			
			if(rs.next()) {
				result = rs.getString("id");
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberFindId 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	//멤버 정보 (my page)
	public MemberDto memberInfo(String id) {
		MemberDto dto = null;
		String sql = "";
		return dto;
	}
	
	//비밀번호 찾기 전 회원정보 맞는 정보인지 체크
	public int memberFindPw(String id, String name, String email) {
		int result = 0;
		String sql = "select count(*) as count\r\n"
				+ "from my_박진호_smokezone_member\r\n"
				+ "where id = ?  and name = ? and email = ? ";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				result = rs.getInt("count");
			}
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberFindPw 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	//새 비밀번호
	public int memberResetPw(String password, String id) {
		int result = 0;
		String sql = "update my_박진호_smokezone_member\r\n"
				+ "set password = ? \r\n"
				+ "where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, password);
			ps.setString(2, id);
			
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("memberResetPw 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	//아이디 중복확인
	public int idCheck(String id) {
		int result = 0;
		String sql = "select id from my_박진호_smokezone_member\r\n"
				+ "where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("idCheck 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	// 내 정보
	public MemberDto getMemberInfo(String id) {
		MemberDto dto = null;
		String sql = "select id, name, email, mobile, to_char(reg_date, 'yyyy-MM-dd') as reg_date "
				+ "from my_박진호_smokezone_member where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			rs = ps.executeQuery();
			if (rs.next()) {
				String m_id     = rs.getString("id");
				String name     = rs.getString("name");
				String email    = rs.getString("email");
				String mobile   = rs.getString("mobile");
				String reg_date = rs.getString("reg_date");
				dto = new MemberDto(m_id, name, "", email, mobile, reg_date);
			}
		} catch (Exception e) {
			System.out.println("getMemberInfo 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}

	// 내 정보 수정 (이름, 이메일, 휴대폰)
	public int memberUpdate(String id, String name, String email, String mobile) {
		int result = 0;
		String sql = "update my_박진호_smokezone_member set name = ?, email = ?, mobile = ? where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, mobile);
			ps.setString(4, id);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("memberUpdate 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 비밀번호 변경 (암호화된 값을 받음)
	public int pwUpdate(String id, String password) {
		int result = 0;
		String sql = "update my_박진호_smokezone_member set password = ? where id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, password);
			ps.setString(2, id);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("pwUpdate 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 회원 탈퇴 : 즐겨찾기 먼저 지우고 회원 삭제
	public int memberDelete(String id) {
		int result = 0;
		try {
			con = DBConnection.getConnection();

			ps = new LogPreparedStatement(con, "delete from my_박진호_smokezone_fav where member_id = ?");
			ps.setString(1, id);
			ps.executeUpdate();
			ps.close();

			ps = new LogPreparedStatement(con, "delete from my_박진호_smokezone_member where id = ?");
			ps.setString(1, id);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("memberDelete 오류");
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	// 마이페이지 : 내가 쓴 글 (제보, 신고, 자유, Q&A)
	public ArrayList<MyPostDto> getMyPostList(String id) {
		ArrayList<MyPostDto> list = new ArrayList<MyPostDto>();
		String sql = "select board, ctrl, no, title, to_char(reg_date, 'yyyy-MM-dd') as reg_date, hit from ("
				+ " select '제보' as board, 'Report' as ctrl, no, zone_name as title, reg_date, '-' as hit"
				+ "   from my_박진호_smokezone_report where member_id = ?"
				+ " union all"
				+ " select '수정 및 신고', 'Fix', no, title, reg_date, '-'"
				+ "   from my_박진호_smokezone_fix where member_id = ?"
				+ " union all"
				+ " select '자유', 'Free', no, title, reg_date, to_char(hit)"
				+ "   from my_박진호_smokezone_free where member_id = ?"
				+ ") order by reg_date desc";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			for (int i = 1; i <= 3; i++) ps.setString(i, id);
			rs = ps.executeQuery();
			while (rs.next()) {
				String board    = rs.getString("board");
				String ctrl     = rs.getString("ctrl");
				String no       = rs.getString("no");
				String title    = rs.getString("title");
				String reg_date = rs.getString("reg_date");
				String hit      = rs.getString("hit");

				MyPostDto dto = new MyPostDto(board, ctrl, no, title, reg_date, hit);
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getMyPostList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
}
