package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import common.DBConnection;
import dto.ZoneDto;

public class ZoneDao {
	private ZoneDao() {}
	private static ZoneDao dao = new ZoneDao();
	public static ZoneDao getDao() { return dao; }
	
	Connection con = null; 
	LogPreparedStatement ps = null; 
	ResultSet rs = null;
	
	// 이미 저장된 공공데이터인지 확인 (source_id 로)
	public boolean existsSource(String sourceId) {
		String sql = "select count(*) from my_박진호_smokezone_zone where source = 'public' and source_id = ?";
		boolean exists = false;
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, sourceId);
			rs = ps.executeQuery();
			if (rs.next()) exists = rs.getInt(1) > 0;
		} catch (Exception e) {
			System.out.println("existsSource 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);               
		}
		return exists;
	}

	// 다음 번호 : Z0001, Z0002 ...
	public String getNextNo() {
		String sql = "select 'Z' || lpad(nvl(max(to_number(substr(no, 2))), 0) + 1, 4, '0') from my_박진호_smokezone_zone";
		String no = "Z0001";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			if (rs.next()) no = rs.getString(1);
		} catch (Exception e) {
			System.out.println("getNextNo 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return no;
	}

	// 저장 (새 구역) : sync_date 도 같이 기록
	public int zoneSave(ZoneDto dto) {
		String sql = "insert into my_박진호_smokezone_zone (no, name, address, latitude, longitude, zone_type, manager, source, source_id, reg_id, reg_date, sync_date) "
				+ "values (?, ?, ?, ?, ?, ?, ?, 'public', ?, 'system', to_date(?, 'yyyy-MM-dd hh24:mi:ss'), sysdate)";
		int result = 0;
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getNo());
			ps.setString(2, dto.getName());
			ps.setString(3, dto.getAddress());
			ps.setString(4, dto.getLatitude());
			ps.setString(5, dto.getLongitude());
			ps.setString(6, dto.getZone_type());
			ps.setString(7, dto.getManager());
			ps.setString(8, dto.getSource_id());
			ps.setString(9, dto.getReg_date());
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("zoneSave 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 갱신 (이미 있는 구역) : 최신 값으로 바꾸고, 폐쇄였다면 다시 open
	public int zoneUpdateFromApi(ZoneDto dto) {
		String sql = "update my_박진호_smokezone_zone set latitude = ?, longitude = ?, zone_type = nvl(?, zone_type), manager = nvl(?, manager), "
				+ "status = 'open', update_id = 'system', update_date = sysdate, sync_date = sysdate "
				+ "where source = 'public' and source_id = ? and nvl(admin_edit, 'n') = 'n'";
		int result = 0;
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getLatitude());
			ps.setString(2, dto.getLongitude());
			ps.setString(3, dto.getZone_type());
			ps.setString(4, dto.getManager());
			ps.setString(5, dto.getSource_id());
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("zoneUpdateFromApi 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 폐쇄 처리 : 이번 최신화 시작 시각 이후로 확인되지 않은 공공데이터 구역
	public int closeMissing(String syncStart, String prefix) {
		String sql = "update my_박진호_smokezone_zone set status = 'closed', update_id = 'system', update_date = sysdate "
				+ "where source = 'public' and status = 'open' "
				+ "and (sync_date is null or sync_date < to_date(?, 'yyyy-MM-dd hh24:mi:ss')) and nvl(admin_edit, 'n') = 'n'";
		int result = 0;
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, syncStart);
			result = ps.executeUpdate();
		} catch (Exception e) {
			System.out.println("closeMissing 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	// 홈 지도용 : 운영 중인 흡연구역 전부 + 평균 별점, 후기 수
	public ArrayList<ZoneDto> getMapList() {
		ArrayList<ZoneDto> list = new ArrayList<ZoneDto>();
		String sql = "select z.no, z.name, z.address, z.latitude, z.longitude, z.zone_type, z.manager, "
				+ "       to_char(r.avg_rating, 'FM0.0') as avg_rating, nvl(r.cnt, 0) as cnt "
				+ "from my_박진호_smokezone_zone z "
				+ "left join ("
				+ "   select zone_no, round(avg(rating), 1) as avg_rating, count(*) as cnt "
				+ "   from my_박진호_smokezone_review group by zone_no"
				+ ") r on z.no = r.zone_no "
				+ "where z.status = 'open' and z.latitude is not null and z.longitude is not null";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			rs = ps.executeQuery();
			while (rs.next()) {
				ZoneDto dto = new ZoneDto(rs.getString("no"), rs.getString("name"), rs.getString("address"),
						rs.getString("latitude"), rs.getString("longitude"), rs.getString("zone_type"),
						rs.getString("manager"), null, null, null);
				dto.setAvg_rating(rs.getString("avg_rating") == null ? "" : rs.getString("avg_rating"));
				dto.setReview_cnt(rs.getString("cnt"));
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getMapList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}

	// 전체 목록 : 검색 결과 개수
	public int getTotalCount(String select, String search) {
		int count = 0;
		String sql = "select count(*) from my_박진호_smokezone_zone "
				+ "where status = 'open' and nvl(" + select + ", ' ') like ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, "%" + search + "%");
			rs = ps.executeQuery();
			if (rs.next()) count = rs.getInt(1);
		} catch (Exception e) {
			System.out.println("getTotalCount 오류 : " + ps.toString());
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return count;
	}

	// 전체 목록 : start ~ end 번째 줄만 (페이징)
	public ArrayList<ZoneDto> getZoneList(String select, String search, int start, int end) {
		ArrayList<ZoneDto> list = new ArrayList<ZoneDto>();
		String sql = "select * from ("
				+ " select rownum as rnum, a.* from ("
				+ "  select no, name, address, latitude, longitude, zone_type, manager"
				+ "  from my_박진호_smokezone_zone"
				+ "  where status = 'open' and nvl(" + select + ", ' ') like ?"
				+ "  order by address, name"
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
				list.add(new ZoneDto(rs.getString("no"), rs.getString("name"), rs.getString("address"),
						rs.getString("latitude"), rs.getString("longitude"), rs.getString("zone_type"),
						rs.getString("manager"), null, null, null));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("getZoneList 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	
	// 즐겨찾기 했는지
	public boolean favExists(String id, String zoneNo) {
		boolean exists = false;
		String sql = "select count(*) from my_박진호_smokezone_fav where member_id = ? and zone_no = ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, zoneNo);
			rs = ps.executeQuery();
			if (rs.next()) exists = rs.getInt(1) > 0;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("getZoneList 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return exists;
	}

	// 즐겨찾기 추가
	public int favAdd(String id, String zoneNo) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_fav (member_id, zone_no, reg_date) values (?, ?, sysdate)";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, zoneNo);
			result = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("favAdd 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 즐겨찾기 해제
	public int favDel(String id, String zoneNo) {
		int result = 0;
		String sql = "delete from my_박진호_smokezone_fav where member_id = ? and zone_no = ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			ps.setString(2, zoneNo);
			result = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("favDel 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 회원의 즐겨찾기 번호 목록
	public ArrayList<String> getFavList(String id) {
		ArrayList<String> list = new ArrayList<String>();
		String sql = "select zone_no from my_박진호_smokezone_fav where member_id = ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			rs = ps.executeQuery();
			while (rs.next()) list.add(rs.getString("zone_no"));
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("getFavList 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
	
	public ZoneDto getZoneView(String no) {
		ZoneDto dto = null;
		String sql = "select z.no, z.name, z.address, z.latitude, z.longitude, z.zone_type, z.manager, "
				+ "       z.description, z.status, "
				+ "       to_char(nvl(z.update_date, z.reg_date), 'yyyy-MM-dd') as edit_date, "
				+ "       r.photo1, r.photo2, r.photo3 "
				+ "from my_박진호_smokezone_zone z "
				+ "left join my_박진호_smokezone_report r on r.zone_no = z.no and r.status = 'ok' "
				+ "where z.no = ?";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, no);
			rs = ps.executeQuery();
			if (rs.next()) {
				dto = new ZoneDto(rs.getString("no"), rs.getString("name"), rs.getString("address"),
						rs.getString("latitude"), rs.getString("longitude"), rs.getString("zone_type"),
						rs.getString("manager"), null, null, null);
				dto.setDescription(rs.getString("description"));
				dto.setStatus(rs.getString("status"));
				dto.setEdit_date(rs.getString("edit_date"));
				dto.setPhoto1(rs.getString("photo1"));
				dto.setPhoto2(rs.getString("photo2"));
				dto.setPhoto3(rs.getString("photo3"));
			}
		} catch (Exception e) {
			System.out.println("getZoneView 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return dto;
	}
	// 관리자 : 구역 수정
	public int zoneUpdate(ZoneDto dto, String adminId) {
		int result = 0;
		String sql = "update my_박진호_smokezone_zone set name = ?, address = ?, zone_type = ?, manager = ?, description = ?, "
				+ "latitude = ?, longitude = ?, admin_edit = 'y', update_id = ?, update_date = sysdate "
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, dto.getName());
			ps.setString(2, dto.getAddress());
			ps.setString(3, dto.getZone_type());
			ps.setString(4, dto.getManager());
			ps.setString(5, dto.getDescription());
			ps.setString(6, dto.getLatitude());
			ps.setString(7, dto.getLongitude());
			ps.setString(8, adminId);
			ps.setString(9, dto.getNo());
			result = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("zoneUpdate 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}

	// 관리자 : 폐쇄 / 다시 열기
	public int zoneStatus(String no, String status, String adminId) {
		int result = 0;
		String sql = "update my_박진호_smokezone_zone set status = ?, admin_edit = 'y', update_id = ?, update_date = sysdate "
				+ "where no = ?";
		try {
			con = DBConnection.getConnection();                 
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, status);
			ps.setString(2, adminId);
			ps.setString(3, no);
			result = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("zoneStatus 오류 : " + ps.toString());
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	
	
	
	//제보에서 존으로
	public int reportToZone(ZoneDto zdto) {
		int result = 0;
		String sql = "insert into my_박진호_smokezone_zone\r\n"
				+ "(no, name, address, latitude, longitude, zone_type, description, reg_date)\r\n"
				+ "values\r\n"
				+ "(?, ?, ?, ?, ?, ?, ?, to_date(?, 'yyyy-MM-dd hh24:mi:ss'))";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, zdto.getNo());
			ps.setString(2, zdto.getName());
			ps.setString(3, zdto.getAddress());
			ps.setString(4, zdto.getLatitude());
			ps.setString(5, zdto.getLongitude());
			ps.setString(6, zdto.getZone_type());
			ps.setString(7, zdto.getDescription());
			ps.setString(8, zdto.getReg_date());
			
			result = ps.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("reportToZone 오류 : "+ps.toString());
		}finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}
	// 마이페이지 : 내 즐겨찾기 (구역 + 평점)
	public ArrayList<ZoneDto> getFavZoneList(String id) {
		ArrayList<ZoneDto> list = new ArrayList<ZoneDto>();
		String sql = "select z.no, z.name, z.address, z.status, "
				+ "       to_char(r.avg_rating, 'FM0.0') as avg_rating "
				+ "from my_박진호_smokezone_fav f "
				+ "join my_박진호_smokezone_zone z on f.zone_no = z.no "
				+ "left join ("
				+ "   select zone_no, round(avg(rating), 1) as avg_rating "
				+ "   from my_박진호_smokezone_review group by zone_no"
				+ ") r on z.no = r.zone_no "
				+ "where f.member_id = ? "
				+ "order by f.reg_date desc";
		try {
			con = DBConnection.getConnection();
			ps = new LogPreparedStatement(con, sql);
			ps.setString(1, id);
			rs = ps.executeQuery();
			while (rs.next()) {
				String no      = rs.getString("no");
				String name    = rs.getString("name");
				String address = rs.getString("address");

				ZoneDto dto = new ZoneDto(no, name, address, null, null, null, null, null, null, null);
				dto.setStatus(rs.getString("status"));
				dto.setAvg_rating(rs.getString("avg_rating") == null ? "" : rs.getString("avg_rating"));
				list.add(dto);
			}
		} catch (Exception e) {
			System.out.println("getFavZoneList 오류" + sql);
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return list;
	}
}