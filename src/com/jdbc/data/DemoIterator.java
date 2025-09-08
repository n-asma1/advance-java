package com.jdbc.data;

import java.util.ArrayList;
import java.util.Iterator;
//code is for checking iterator cursor and type safety problem
public class DemoIterator {
	public static void main(String args[]) {
		ArrayList al=new ArrayList();
		al.add("asma");
		al.add("husna");
		al.add("fouziya");
		al.add(1234567890);
		al.add("fouziyan");
		
		ManagerDao.sendToMessage(al);
		System.out.println("--------------------");
		//using generics provides type safety reduces the code length
		ArrayList<String> nameList=new ArrayList<>();
		nameList.add("ravi");
		nameList.add("kiran");
		ManagerDao.sendToManagerTypeSafe(nameList);
		}
}

