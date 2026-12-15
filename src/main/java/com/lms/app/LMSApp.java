package com.lms.app;

import java.sql.SQLException;
import java.util.Scanner;

public class LMSApp {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		while (true) {
			int choice=displayMainMenu();
			switch (choice) {
			case 1:
				UserFunction userFunction=new UserFunction();
				userFunction.userOperation();
				break;
			case 2:
				BookIssueFunction issueFunction=new BookIssueFunction();
				issueFunction.issueOperations();
				break;
			case 3:
				BookFunction bookFunction=new BookFunction();
				bookFunction.bookOperation();
				break;
			case 4:
				ReturnBookOperation returnBookOperation=new ReturnBookOperation();
				returnBookOperation.ReturnBookOerration();
				break;
			case 5:
				AdditionalFeaturesApp additionalFeaturesApp=new AdditionalFeaturesApp();
				additionalFeaturesApp.additionalFeatures();
				break;
			case 6:
				BookInventoryFunction bookInventoryFunction=new BookInventoryFunction();
				bookInventoryFunction.BookInventoryOperation();
				break;
			case 7:
				return;
			default:
				System.out.println("Invaled choice.");
				break;
			}
		}
	}
	public static int displayMainMenu() {
		Scanner scanner = new Scanner(System.in);
		System.out.printf("....Menu.... %n 1)User Operations%n 2)Issue Operations %n 3)Book Operation %n 4)Return Book Operation %n 5)AdditionalFeatures %n 6)Book Inventory Operation%n 7)Exit %n ");
		System.out.println("Enter your choice: ");
		int choice = scanner.nextInt();
		return choice;
	}

}
