package com.lms.app;

import java.util.List;
import java.util.Scanner;

import com.lms.service.BookIssueServices;
import com.lms.service.ReturnBookService;

public class ReturnBookOperation {
	public void ReturnBookOerration() throws ClassNotFoundException {
		while(true) {
			int choice=displayReturnBookOperationMenu();
			switch(choice) {
			case 1:
				listAllIssuedBook();
				returnBook();
				break;
			case 2:
				listReturnedBooksNoFine();
				break;
			case 3:
				listReturnBooksWithFine();
				break;
			case 4:
				listAllIssuedBook();
				break;
			case 5:
				return;
			default :
				System.out.println("Invalid Choice.");
			}
		}
		
	}
	public static int displayReturnBookOperationMenu() {
		Scanner scanner=new Scanner(System.in);
		System.out.printf("....Return Menu.... %n 1)Return Book %n 2)List Returned Books With No Fine %n 3)List Return Books With Fine %n 4)List All Issue Books %n 5)Return To Menu %n");
		System.out.println("Enter Your Choice : ");
		int choice=scanner.nextInt();
		return choice;
	}
	public static void returnBook() {
		Scanner scanner=new Scanner(System.in);
		ReturnBookService returnBookService=new ReturnBookService();
		System.out.println("Entre Issue ID : ");
		ReturnBook returnBook = returnBookService.returnBook(scanner.nextInt());
		if (returnBook.getErrorCode()==1) {
			System.out.println("Book Returned Successful.");
			System.out.println("The Due Date Is "+returnBook.getReturnDate());
			System.out.println("Fine Amount = "+returnBook.getFineAmount());
		} else if(returnBook.getErrorCode()==100) {
			System.out.println("Sorry Issue ID Not Match.");
		} else {
			System.out.println("Book Return Unsuccessful.");
		}
		
	}
	public static void listReturnedBooksNoFine() {
		ReturnBookService returnBookService=new ReturnBookService();
		List<ReturnBook> returnBooks=returnBookService.listReturnedBooksNoFine();
		for(ReturnBook returnBook: returnBooks) {
			System.out.println(returnBook);
		}
		
	}
	public static void listReturnBooksWithFine() {
		ReturnBookService returnBookService=new ReturnBookService();
		List<ReturnBook> returnBooks=returnBookService.listReturnBooksWithFine();
		for(ReturnBook returnBook: returnBooks) {
			System.out.println(returnBook);
		}
		
	}
	public static void listAllIssuedBook() throws ClassNotFoundException {
		BookIssueServices issueService = new BookIssueServices();
		List<BookIssue> issuedBookList = issueService.listAllIssuedBooks();
		for (BookIssue bookIssues : issuedBookList) {
			System.out.println(bookIssues);
		}
	}

}
