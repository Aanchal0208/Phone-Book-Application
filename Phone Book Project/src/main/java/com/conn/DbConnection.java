package com.conn;

import java.sql.*;

public class DbConnection {
	private static Connection conn;
	
	public static Connection getconn() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/phonebook","root","root");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	

}
