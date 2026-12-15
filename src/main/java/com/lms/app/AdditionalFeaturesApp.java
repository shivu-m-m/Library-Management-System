package com.lms.app;

import java.util.List;
import java.util.Scanner;
import com.lms.service.AdditionalFeaturesService;
import java.time.LocalDate;

public class AdditionalFeaturesApp {
	public void additionalFeatures() throws ClassNotFoundException {
		while(true) {
			Scanner scanner=new Scanner(System.in);
			System.out.printf("...Menu...%n1)Search Book By Title %n2)Display Top 2 Most Borrowed Books In library %n3)Search Issue Books From Date And To Date %n4)Return To Main Menu %n");
			System.out.println("Enter your choice : ");
			int choice=scanner.nextInt();
			switch(choice) {
			case 1:
				AdditionalFeaturesService additionalFeaturesService=new AdditionalFeaturesService();
				System.out.println("Enter Book title : ");
				String bookTitle=scanner.next();
				List<Book> bookIsAvailable=additionalFeaturesService.searchBookByTitle(bookTitle);
				for(Book book:bookIsAvailable) {
					System.out.println(book);
				}
				break;
			case 2:
				additionalFeaturesService=new AdditionalFeaturesService();
				List<String> bookDetails=additionalFeaturesService.listTeMostBorrowedBook();
				for(String book:bookDetails) {
					System.out.println(book);
				}
				break;
			case 3:
				additionalFeaturesService=new AdditionalFeaturesService();
				System.out.println("Enter The From Date ex(yyyy MM dd) : ");
				LocalDate fromDate=LocalDate.of(scanner.nextInt(),scanner.nextInt(),scanner.nextInt());
				System.out.println("Enter The To Date ex(yyyy MM dd) : ");
				LocalDate toDate=LocalDate.of(scanner.nextInt(),scanner.nextInt(),scanner.nextInt());
				System.out.println("From Date : "+fromDate+" To Date : "+toDate);
				List<BookIssue> issuedBooksDetails= additionalFeaturesService.listRangIssuedBooks(fromDate, toDate);
				for(BookIssue issuedBookDetails: issuedBooksDetails) {
					System.out.println(issuedBookDetails);
				}
				break;
			case 4:
				return;
			default :
				System.out.println("Invalid Choice.");
			}
		}
	}

}
