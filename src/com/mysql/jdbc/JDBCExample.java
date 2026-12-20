package com.mysql.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCExample {

	public static void main(String[] args) {
		System.out.println("Steps for cinncetiong jdbc to database");
		try {
			// step 1 :
			Class.forName("com.mysql.cj.jdbc.Driver");
			// step 2:
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Root");
			// step 3 :
			Statement st = con.createStatement();
			// step 4 :
			int n = st.executeUpdate("insert into student values(3, 'Balu', 67)");
			if (n > 0) {
				System.out.println(n + "row affected");
			} else {
				System.out.println("Some thing went wrong !!");
			}
			con.close();

		} catch (Exception e) {
			System.out.println(e);
		}
	}

}

//1) Complete JDBC steps and revise concepts