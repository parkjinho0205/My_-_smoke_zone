package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;

import common.DBConnection;
import dto.ReviewDto;

public class ReviewDao {
	private ReviewDao () {};
	private static ReviewDao dao = new ReviewDao();
	public static ReviewDao getdao() {
		return dao;
	}
	
	Connection con = null;
	LogPreparedStatement ps = null;
	ResultSet rs = null;
	
	public String getReviewNo() {
		String no ="";
		String sql = "select max(no) as no\r\n"
				+ "from my_박진호_smokezone_review";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				no = rs.getString("no"); //RV000
				if (no == null) no = "RV000";
				no = no.substring(2);	 //000
				int num = Integer.parseInt(no) + 1; //0 + 1
				DecimalFormat df = new DecimalFormat("RV000");
				no = df.format(num); // RV001
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("getReviewNo 오류 "+sql);
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return no;
	}
	
	//리뷰 저장
	public int reviewSave(ReviewDto dto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_review\r\n"
				+ "(no, zone_no, member_id, rating, content)\r\n"
				+ "values\r\n"
				+ "(?, ?, ?, ?, ?)";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getZone_no());
			ps.setString(3, dto.getMember_id());
			ps.setString(4, dto.getRating());
			ps.setString(5, dto.getContent());
			result= ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reviewSave 오류"+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	
	//구역의 후기 목록 (최신순)
	public ArrayList<ReviewDto> getZoneReviewList(String zoneNo) {
		ArrayList<ReviewDto> list = new ArrayList<ReviewDto>();
		String sql = "select r.no, r.zone_no, r.member_id, r.rating, r.content, "
				+ "to_char(r.reg_date, 'yyyy-MM-dd') as reg_date, m.name as member_name "
				+ "from my_박진호_smokezone_review r, my_박진호_smokezone_member m "
				+ "where r.member_id = m.id and r.zone_no = ? "
				+ "order by r.reg_date desc";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, zoneNo);
			rs = ps.executeQuery();
			while (rs.next()) {
				ReviewDto dto = new ReviewDto(rs.getString("no"), rs.getString("zone_no"),
						rs.getString("member_id"), rs.getString("rating"), rs.getString("content"));
				dto.setMember_name(rs.getString("member_name"));
				dto.setReg_date(rs.getString("reg_date"));
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getZoneReviewList 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	
	
	//구역의 평균 별점과 후기 수
	public String[] getZoneScore(String zoneNo) {
		String[] score = { "", "0" };
		String sql = "select to_char(round(avg(rating), 1), 'FM0.0') as avg_rating, count(*) as cnt "
				+ "from my_박진호_smokezone_review where zone_no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, zoneNo);
			rs = ps.executeQuery();
			if (rs.next()) {
				score[0] = rs.getString("avg_rating") == null ? "" : rs.getString("avg_rating");
				score[1] = rs.getString("cnt");
			}
		} catch (Exception e) {
			System.out.println("getZoneScore 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return score;
	}
	
	
	//후기는 한사람당 한개
	// 이 구역에 이 회원이 후기를 이미 썼는지
	public boolean reviewExists(String zoneNo, String memberId) {
		boolean exists = false;
		String sql = "select count(*) from my_박진호_smokezone_review where zone_no = ? and member_id = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, zoneNo);
			ps.setString(2, memberId);
			rs = ps.executeQuery();
			if (rs.next()) exists = rs.getInt(1) > 0;
		} catch (Exception e) {
			System.out.println("reviewExists 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return exists;
	}
	// 후기 목록 : 검색 결과 개수
	public int getReviewCount(String col, String search) {
		int count = 0;
		String sql = "select count(*) "
				+ "from my_박진호_smokezone_review r, my_박진호_smokezone_zone z "
				+ "where r.zone_no = z.no and " + col + " like ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			rs = ps.executeQuery();
			if (rs.next()) count = rs.getInt(1);
		} catch (Exception e) {
			System.out.println("getReviewCount 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return count;
	}

	// 후기 목록 : start ~ end 번째 줄만 (최신순)
	public ArrayList<ReviewDto> getReviewList(String col, String search, int start, int end) {
		ArrayList<ReviewDto> list = new ArrayList<ReviewDto>();
		String sql = "select * from ("
				+ " select rownum as rnum, a.* from ("
				+ "  select r.no, r.zone_no, r.member_id, r.rating, r.content,"
				+ "         to_char(r.reg_date, 'yyyy-MM-dd') as reg_date,"
				+ "         m.name as member_name, z.name as zone_name"
				+ "  from my_박진호_smokezone_review r, my_박진호_smokezone_member m, my_박진호_smokezone_zone z"
				+ "  where r.member_id = m.id and r.zone_no = z.no and " + col + " like ?"
				+ "  order by r.no desc"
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
				ReviewDto dto = new ReviewDto(rs.getString("no"), rs.getString("zone_no"),
						rs.getString("member_id"), rs.getString("rating"), rs.getString("content"));
				dto.setMember_name(rs.getString("member_name"));
				dto.setZone_name(rs.getString("zone_name"));
				dto.setReg_date(rs.getString("reg_date"));
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getReviewList 오류" + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	
	
	//상세보기
	public ReviewDto reviewView(String no) {
		ReviewDto dto = null;
		String sql = "select a.no, a.zone_no, c.name as zone_name, a.member_id, b.name as member_name, a.rating, a.content, to_char(a.reg_date, 'yyyy-MM-dd hh24:mi') as reg_date, to_char(a.update_date, 'yyyy-MM-dd hh24:mi') as update_date\r\n"
				+ "from my_박진호_smokezone_review a, my_박진호_smokezone_member b, my_박진호_smokezone_zone c\r\n"
				+ "where a.member_id = b.id and a.zone_no = c.no\r\n"
				+ "and a.no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if(rs.next()) {
				String zone_no = rs.getString("zone_no");
				String zone_name = rs.getString("zone_name");
				String member_id = rs.getString("member_id");
				String member_name = rs.getString("member_name");
				String rating = rs.getString("rating");
				String content = rs.getString("content");
				String reg_date = rs.getString("reg_date");
				String update_date = rs.getString("update_date");
				
				dto = new ReviewDto(no, zone_no, zone_name, member_id, member_name, rating, content, reg_date, update_date);
			}
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reviewView 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return dto;
	}
	
	
	//리뷰 업데이트
	public int reviewUpdate(ReviewDto dto) {
		int result = 0;
		String sql = "update my_박진호_smokezone_review\r\n"
				+ "set rating = ?, content=?, update_date = to_date(?, 'yyyy-MM-dd hh24:mi:ss')\r\n"
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1,dto.getRating());
			ps.setString(2,dto.getContent());
			ps.setString(3,dto.getUpdate_date());
			ps.setString(4,dto.getNo());
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reviewUpdate 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	
	//리뷰 삭제
	public int reviewDelete(String no) {
		int result = 0;
		String sql = "delete my_박진호_smokezone_review\r\n"
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			result = ps.executeUpdate();
			
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reviewDelete 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		
		return result;
	}
	// 마이페이지 : 내가 쓴 후기 (최신순)
	public ArrayList<ReviewDto> getMyReviewList(String id) {
		ArrayList<ReviewDto> list = new ArrayList<ReviewDto>();
		String sql = "select r.no, r.zone_no, r.member_id, r.rating, r.content, "
				+ "       to_char(r.reg_date, 'yyyy-MM-dd') as reg_date, z.name as zone_name "
				+ "from my_박진호_smokezone_review r, my_박진호_smokezone_zone z "
				+ "where r.zone_no = z.no and r.member_id = ? "
				+ "order by r.no desc";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no        = rs.getString("no");
				String zone_no   = rs.getString("zone_no");
				String member_id = rs.getString("member_id");
				String rating    = rs.getString("rating");
				String content   = rs.getString("content");

				ReviewDto dto = new ReviewDto(no, zone_no, member_id, rating, content);
				dto.setReg_date(rs.getString("reg_date"));
				dto.setZone_name(rs.getString("zone_name"));
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getMyReviewList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
}
