package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsePreparedForRetriving {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/project1","root","A1s2m3a4@");
		Statement statement=connection.createStatement();
		String sql="select * from person";
		PreparedStatement ps=connection.prepareStatement(sql);
		ResultSet set=ps.executeQuery();
		while(set.next()) {
			System.out.println(set.getInt(1)+" | "+set.getString(2));
		}
	}
	}


