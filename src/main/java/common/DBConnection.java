package common;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
	//DB 접속 끊기
	public static void closeDB(Connection con, PreparedStatement ps, ResultSet rs) {
		
		if (rs != null) {
			try {
				rs.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		if (ps != null) {
			try {
				ps.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		if (con != null) {
			try {
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	// 메소드 앞에 아무것도 안써있으면 기본적으로 package 써있음
	// public 쓰면 어디서든 사용 가능/ private 는 클래스 안에서만 사용 가능
	public static Connection getConnection(){
		Connection con = null;
		
		// 1번째 oracle driver  가져온다.
		try { 
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		// 2번째 : DB에 접속한다.
		String db_url = "jdbc:oracle:thin:@jsl505-001:1521/xe"; //DB 주소
		String db_user = "ai_01"; 								//계정 ID
		String db_password = "1234"; 							//계정 비번
		
		try {
			con = DriverManager.getConnection(db_url, db_user, db_password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return con;
	}
	
	
	
}
