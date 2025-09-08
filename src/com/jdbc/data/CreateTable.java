package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","A1s2m3a4@");
		Statement statement=connection.createStatement();
//		statement.executeUpdate("create database project1");
		statement.executeUpdate("create table project1.person(id int,name varchar(50))");
		connection.close();
		System.out.println("success=====");
	}

}


