package com.lms.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.lms.app.User;
import com.lms.dao.DBConnection;

public class UserDAO {
	public int addUser(User user) throws ClassNotFoundException {
		DBConnection dbconnection=new DBConnection();
		int result=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("insert into User(userId,name,deptId,phoneNumber,type) values (?,?,?,?,?)");
			preparedstatement.setString(1, user.getUserId());
			preparedstatement.setString(2, user.getName());
			preparedstatement.setInt(3, user.getDeptId());
			preparedstatement.setLong(4, user.getPhoneNumber());
			preparedstatement.setString(5, String.valueOf(user.getType()));
			result=preparedstatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}
	public int deactiveUser(String id) throws ClassNotFoundException {
		DBConnection dbconnection=new DBConnection();
		int result=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("update User set userStatus='Deactive' where userId=?;");
			preparedstatement.setString(1, id);
			result=preparedstatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
		
	}
	public List<User> listAllUsers() throws ClassNotFoundException {
		DBConnection dbconnection=new DBConnection();
		List<User> users=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from User");
			ResultSet resultset=preparedstatement.executeQuery();
			while(resultset.next()) {
				String userId=resultset.getString("userId");
				String name=resultset.getString("name");
				int deptId=resultset.getInt("deptId");
				long PhoneNumber=resultset.getLong("phoneNumber");
				String type=resultset.getString("type");
				String userStatus=resultset.getString("userStatus");
				users.add(new User(userId,name,deptId,PhoneNumber,type,userStatus));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return users;
			
	}
	public boolean isUserExisted(String userID) throws SQLException {
		DBConnection dbconnection=new DBConnection();
		List<User> users=new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=dbconnection.getConnection();
			PreparedStatement preparedstatement=connection.prepareStatement("select * from User where userId=?");
			preparedstatement.setString(1, userID);
			ResultSet resultset=preparedstatement.executeQuery();
			while(resultset.next()) {
				return true;
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
