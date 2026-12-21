package com.mysql.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCexample2 {

	public static void main(String[] args){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root","Root");
			Statement st = connection.createStatement();
			ResultSet n = st.executeQuery("select * from student");
			while(n.next()) {
				 System.out.println(n.getInt(1));
				 System.out.println(n.getString(2));
				 System.out.println(n.getInt(3));
			}
			connection.close();
		}catch(Exception e) {
			System.out.println("Hell answers to me");
		}
		
	}

}
