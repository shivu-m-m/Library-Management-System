package com.lms.service;

import com.lms.dao.LoginDAO;

public class LoginService {
	public int login(int adminId,String password) {
		LoginDAO adminDAO=new LoginDAO();
		int isAdminLogin=adminDAO.login(adminId, password);
		return isAdminLogin;
	}

}
