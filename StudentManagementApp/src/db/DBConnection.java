package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
	private static final String USER = "root";
	private static final String PASSWORD= "";
	
	public static Connection getConnection() {
		
		Connection conn = null;
		
		try {
			
			conn = DriverManager.getConnection(URL, USER, PASSWORD);
			System.out.println("Database Connected Successfully");	
			
			} catch (Exception e) {
				
				System.out.println("Database Connected failed");
				e.printStackTrace();
				
				
				
			}
		return conn;
			
			}
	}


