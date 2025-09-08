package com.jdbc.data;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver"); //loading drivers
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","A1s2m3a4@");
		Statement statement=connection.createStatement();
		statement.executeUpdate("insert into project1.person values(567,'Asma')");
		connection.close();
		System.out.println("success data is inserted");
	}

}
