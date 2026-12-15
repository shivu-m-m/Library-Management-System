package com.lms.app;

import java.util.List;
import java.util.Scanner;

import com.lms.service.BookService;

public class BookFunction {
	public void bookOperation() {
		while(true) {
			int choice=displayBookFunctionMenu();
			switch(choice) {
			case 1:
				addNewBook(null);
				break;
			case 2:
				removeBook();
				break;
			case 3:
				listdAllBooks();
				break;
			case 4:
				return;
			default :
				System.out.println("Invalid Choice.");
			}
		}
	}
	public int displayBookFunctionMenu() {
		Scanner scanner=new Scanner(System.in);
		System.out.printf("....Book Menu....%n1)Add New Book %n2)Remove Book%n3)Read All Books %n4)Return To Main Menu %n");
		System.out.println("Enter your choice : ");
		int choice=scanner.nextInt();
		return choice;
	}
	public Book readBookDetails() {
		Book book=new Book();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Book Inventory ID : ");
		book.setBookInventoryId(scanner.nextInt());
		System.out.println("Enter Department ID : ");
		book.setDeptId(scanner.nextInt());
		System.out.println("Enter Title : ");
		book.setTitle(scanner.next());
		System.out.println("Enter Publisher ID : ");
		book.setPublisherId(scanner.nextInt());
		System.out.println("Enter Author Name : ");
		book.setAuthorName(scanner.next());
		System.out.println("Enter Book Volume : ");
		book.setVolume(scanner.nextInt());
		System.out.println("Enter Price : ");
		book.setPrice(scanner.nextDouble());
		return book;
	}
	public int addNewBook(Book book) {
		BookService bookService=new BookService();
		Book books=book;
		if (book==null) {
			books=readBookDetails();
		}
		int isBookAdded=bookService.addBook(books);
		if(isBookAdded>0) {
			System.out.println("Book Added Successful.");
		}else {
			System.out.println("Book Added Unsuccessful.");
		}
		return isBookAdded;
	}
	public void removeBook() {
		BookService bookService=new BookService();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Book ID to Remove : ");
		int isRemoveBook=bookService.removeBook(scanner.nextInt());
		if (isRemoveBook>0) {
			System.out.println("Book Remove Successful.");
		} else {
			System.out.println("Book Remove Unseccessful.");
		}
		
	}
	public List<Book> listdAllBooks() {
		BookService bookService=new BookService();
		List<Book> book=bookService.listAllBooks();
		for(Book bookDetails: book) {
			System.out.println(bookDetails);
		}
		return book;
	}

}
