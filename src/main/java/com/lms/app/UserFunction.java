package com.lms.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.lms.service.UserService;

public class UserFunction {
	public void userOperation() throws ClassNotFoundException, SQLException {
		while (true) {
			int choice=displayUserMenu();
			switch (choice) {
			case 1:
				addNewUser();
				break;
			case 2:
				deactiveUser();
				break;
			case 3:
				listAllUsers();
				break;
			case 4:
				return;
			default:
				System.out.println("Invaled choice.");
				break;
			}
		}
	}
	
	public int displayUserMenu() {
		Scanner scanner = new Scanner(System.in);
		System.out.printf("....Menu....%n 1)Add New User %n 2)Deactive user %n 3)Read All User Details %n 4)Return To Main %n ");
		System.out.println("Enter your choice: ");
		int choice = scanner.nextInt();
		return choice;
	}
	
	public User readUserDetails() {
		User user = new User();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter User Id: ");
		user.setUserId(scanner.next());
		System.out.println("Enter User name: ");
		user.setName(scanner.next());
		System.out.println("Enter Department ID: ");
		user.setDeptId(scanner.nextInt());
		System.out.println("Enter User Phone Number: ");
		user.setPhoneNumber(scanner.nextLong());
		System.out.println("Enter Type Student/Staff: ");
		String type = scanner.next();
		user.setType(type);
		return user;
	}
	public void addNewUser() throws ClassNotFoundException, SQLException {
		UserService userservice = new UserService();
		User user = readUserDetails();
		int isUserAddedSuccessfully = userservice.addUser(user);
		if (isUserAddedSuccessfully > 0) {
			System.out.println("User detailes added Successful.");
		} else {
			System.out.println("User detailes added Unsuccessful.");
		}
	}
	public void deactiveUser() throws ClassNotFoundException {
		UserService userservice = new UserService();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the User ID to remove: ");
		int isUserRemoved = userservice.deactiveUser(scanner.next());
		if (isUserRemoved > 0) {
			System.out.println("User Deactive Successful.");
		} else {
			System.out.println("User Deactive Unsuccessful.");
		}
	}
	public void listAllUsers() throws ClassNotFoundException {
		UserService userservice = new UserService();
		List<User> userList = userservice.listAllUsers();
		for (User userDetails : userList) {
			System.out.println(userDetails);
		}
	}

}
