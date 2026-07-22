	package database;

	import java.sql.Connection;
	import java.sql.DriverManager;

	public class DBConnection {

	    public static Connection getConnection() {

	        Connection con = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/ai_interview_coach",
	                    "root",
	                    "123456789");

	            System.out.println("Database Connected Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return con;
	    }
	}

