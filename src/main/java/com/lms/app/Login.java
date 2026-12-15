package com.lms.app;
import java.util.Scanner;
import com.lms.service.LoginService;

public class Login {
	public static void main(String[] args) {
		Scanner  scanner=new Scanner(System.in);
		LoginService loginService=new LoginService();
		System.out.println("Enter the Admin Id : ");
		int id=scanner.nextInt();
		System.out.println("Enter Admin Password : ");
		String pass=scanner.next();
		int isAdminLogin=loginService.login(id, pass);
		if(isAdminLogin==1) {
			System.out.println("Admin is Login Seccessfully.");
		} else {
			System.out.println("Invalid User ID or Password.");
		}
	}
	
	
	

}
