package com.iispl.model;

import java.util.ArrayList;

import com.iispl.dao.DBOperations;

public class DataBeanList {
	
	public ArrayList<DataBean> getDataBeanList() {
		ArrayList<DataBean> dataBeanList = new ArrayList<DataBean>();
		
		dataBeanList.add(new DataBean("Manisha", "India", "B508, Lohari,Garden"));
		dataBeanList.add(new DataBean("Dennis Ritchie", "USA", "Address address"));
		dataBeanList.add(new DataBean("V.Anand", "India", "my Home"));
		dataBeanList.add(new DataBean("Shrinath", "California", "1138 Chandigarh"));
		
		return dataBeanList;
	}
	
	public ArrayList<UserDataBean> getUserDataBeanList() {
		ArrayList<UserDataBean> dataBeanList = DBOperations.getUserData();		
		System.out.println(dataBeanList);
		return dataBeanList;
	}


}
