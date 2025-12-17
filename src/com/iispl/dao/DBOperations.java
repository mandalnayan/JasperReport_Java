package com.iispl.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;

import com.iispl.model.UserDataBean;

public class DBOperations {
	
	/**
	 * Fetching user data
	 * @return
	 */
	public static ArrayList<UserDataBean>getUserData() {
		Connection con = DBConnection.getConnection();
		ArrayList<UserDataBean> list = new ArrayList<>();
		try {
			Statement stmt = con.createStatement();
			
			ResultSet rs = stmt.executeQuery("Select * from users");
			while(rs.next()) {
				UserDataBean user = new UserDataBean(
				        rs.getLong("user_id"),
				        rs.getString("full_name"),
				        rs.getString("email"),
				        rs.getString("phone"),
				        rs.getString("role"),
				        rs.getString("status"),
				        rs.getTimestamp("created_at"),
				        rs.getTimestamp("updated_at")
				    );
				list.add(user);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;	
		
	}
	
}
