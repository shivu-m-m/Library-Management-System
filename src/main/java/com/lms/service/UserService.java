package com.lms.service;

import java.sql.SQLException;
import java.util.List;

import com.lms.app.User;
import com.lms.dao.UserDAO;

public class UserService {
	public int addUser(User user) throws ClassNotFoundException, SQLException {
		UserDAO dao=new UserDAO();
		boolean isUserExisted=isUserExisted(user.getUserId());
		if(isUserExisted) {
			return 100;
		} else {
			int result=dao.addUser(user);
			return result;
		}
		
	}
	public int deactiveUser(String id) throws ClassNotFoundException {
		UserDAO dao=new UserDAO();
		int result=dao.deactiveUser(id);
		dao.getClass();
		return result;
	}
	public static List<User> listAllUsers() throws ClassNotFoundException {
		UserDAO dao=new UserDAO();
		List<User> users=dao.listAllUsers();
		dao.getClass();
		return users;
		
	}
	public boolean isUserExisted(String userID) throws SQLException {
		UserDAO dao=new UserDAO();
		return dao.isUserExisted(userID);
	}

}
