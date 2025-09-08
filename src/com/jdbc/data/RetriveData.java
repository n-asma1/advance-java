package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class RetriveData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/project1","root","A1s2m3a4@");
		Statement statement=connection.createStatement();
		ResultSet set=statement.executeQuery("select * from person");
		while(set.next()) {
			System.out.println(set.getInt(1)+" | "+set.getString(2));
		}
	}

}
