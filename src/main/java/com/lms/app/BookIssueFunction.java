package com.lms.app;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.lms.service.BookIssueServices;

public class BookIssueFunction {
	
	public void issueOperations() throws ClassNotFoundException {
		while (true) {
			int choice=displayIssueMenu();
			switch (choice) {
			case 1:
				issueBook();
				break;
			case 2:
				listAllIssuedBook();
				break;
			case 3:
				lastWeekIssuedBookList();
				break;
			case 4:
				lastMonthIssuedBookList();
				break;
			case 5:
				
				return;
			default:
				System.out.println("Invalid Choice.");
			}
			
		}

	}
	
	public static int displayIssueMenu() {
		Scanner scanner = new Scanner(System.in);
		System.out.printf("....Issue Menu.... %n 1)Issue Book %n 2)List All Issued Books %n 3)List One Week Issued Books%n 4)List One Month Issued Books%n 5)Return To Main Manu %n");
		System.out.println("Enter your choice : ");
		int choice = scanner.nextInt();
		return choice;
	}
	
	public static void issueBook() {
		BookIssueServices issueService = new BookIssueServices();
		BookIssue bookIssue = bookIssue();
		int isBookIssued = issueService.issueBook(bookIssue);
		if (isBookIssued == 1) {
			System.out.println("Book Issued Successful");
		} else if (isBookIssued == 100) {
			System.out.println("Sorry Book is not Available.");
		} else {
			System.out.println("Book Issued Unsuccessful");
		}
	}
	
	public static void listAllIssuedBook() throws ClassNotFoundException {
		BookIssueServices issueService = new BookIssueServices();
		List<BookIssue> issuedBookList = issueService.listAllIssuedBooks();
		for (BookIssue bookIssues : issuedBookList) {
			System.out.println(bookIssues);
		}
	}
	
	public static void lastWeekIssuedBookList() throws ClassNotFoundException {
		BookIssueServices issueService = new BookIssueServices();
		LocalDate today=LocalDate.now();
		LocalDate oneWeekBack=today.minusDays(07);
		System.out.println("From Date : "+oneWeekBack+" To Date : "+today);
		List<BookIssue> lastWeekIssuedBookList = issueService.listLastWeekIssuedBooks(today,oneWeekBack);
		if (lastWeekIssuedBookList == null) {
			System.out.println("No issued Books");
			return;
		} else {
			for (BookIssue bookIssues : lastWeekIssuedBookList) {
				System.out.println(bookIssues);
			}
		}
	}
	
	public static void lastMonthIssuedBookList() throws ClassNotFoundException {
		BookIssueServices issueService = new BookIssueServices();
		LocalDate today=LocalDate.now();
		LocalDate oneMonthBack=today.minusDays(30);
		System.out.println("From Date : "+oneMonthBack+" To Date : "+today);
		List<BookIssue> lastMonthIssuedBookList = issueService.listOfLastOneMonthIssuedBooks(today,oneMonthBack);
		if (lastMonthIssuedBookList == null) {
			System.out.println("No issued Books");
			return;
		} else {
			for (BookIssue bookIssues : lastMonthIssuedBookList) {
				System.out.println(bookIssues);
			}
		}
		
	}
	
	public static BookIssue bookIssue() {
		BookIssue bookIssue = new BookIssue();
		BookInventoryFunction bookInventoryFunction=new BookInventoryFunction();
		Scanner scanner = new Scanner(System.in);
		bookInventoryFunction.searchByTitle();
		System.out.println("Select your Book.");
		System.out.println("Enter Book Inventory ID: ");
		bookIssue.setBookInventoryId(scanner.nextInt());
		System.out.println("Enter User ID: ");
		bookIssue.setUserId(scanner.next());
		LocalDate issueDate = LocalDate.now();
		LocalDate dueDate=issueDate.plusDays(14);
		System.out.println("The Issue Date : "+issueDate+" The Due Date : "+dueDate);
		bookIssue.setIssueDate(Date.valueOf(issueDate));
		bookIssue.setDueDate(Date.valueOf(dueDate));
		return bookIssue;
	}

}
