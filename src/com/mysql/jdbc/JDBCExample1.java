package com.mysql.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JDBCExample1 {

	public void fetchData() {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Root");
		PreparedStatement ps = con.prepareStatement("select * from student");
		ResultSet rs = ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt(1) + ":" + rs.getString(2) + " : " + rs.getInt(3));
		}
		con.close();
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	public void insertData() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Root");
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, 5);
			ps.setString(2, "Rohit Sharma");
			ps.setInt(3, 45);
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println(result + "rows inserted successfully");
			}
			else {
				System.out.println("Something went wrong!!");
			}
			con.close();
			
		}catch (Exception e) {
			System.out.println(e);
		}
	}
}
