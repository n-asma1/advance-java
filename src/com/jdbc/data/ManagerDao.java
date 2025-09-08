package com.jdbc.data;

import java.util.ArrayList;
import java.util.Iterator;

public class ManagerDao {
	public static void sendToMessage(ArrayList al) {
		String[] names=new String[al.size()];
		int value =1;
		Iterator itr=al.iterator();
		while(itr.hasNext()) {
			Object obj=itr.next();
			if(obj instanceof String) {
			String strId=(String) obj;
			System.out.println(strId+1);
			}else {
				System.out.println(obj);
			}
		}
	}

	public static void sendToManagerTypeSafe(ArrayList<String> nameList) {
		Iterator itr=nameList.iterator();
		while(itr.hasNext()) {
			String str=(String) itr.next();
			System.out.println(str+1);
		}
		
	}
	
}
