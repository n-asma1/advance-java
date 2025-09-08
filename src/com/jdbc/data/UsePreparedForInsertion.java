package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class UsePreparedForInsertion {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/project1","root","A1s2m3a4@");
		String sql="insert into person values(?,?)";
		//ps provides setters statement to insert the data
		//it always start from index 1
		PreparedStatement ps=connection.prepareStatement(sql);
		ps.setInt(1, 555);
		ps.setString(2, "rajesh");
		ps.executeUpdate();
		connection.close();
		System.out.println("inserted");
	}

}
