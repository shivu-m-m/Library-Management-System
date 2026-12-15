package com.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {
	public int login(int adminId,String password) {
		int isAdminLogined=0;
		DBConnection dbConnection=new DBConnection();
		try {
			Connection connection =dbConnection.getConnection();
			PreparedStatement preparedStatement=connection.prepareStatement("select adminId,adminPassWord from Admin where adminId=?;");
			preparedStatement.setInt(1,adminId);
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				int id=resultSet.getInt("adminId");
				String pass=resultSet.getString("adminPassWord");
				if (id==adminId && password.equals(pass)) {
					isAdminLogined=1;
					return isAdminLogined;
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return isAdminLogined;
	}

}
