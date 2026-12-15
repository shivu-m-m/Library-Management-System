package com.lms.app;
import java.util.List;
import java.util.Scanner;
import com.lms.service.BookInventoryService;

public class BookInventoryFunction {
	public void BookInventoryOperation () {
		while(true) {
			Scanner scanner=new Scanner(System.in);
			int choice=displayMenu();
			switch(choice) {
			case 1:
				addNewBookInventory();
				break;
			case 2:
				listAllInventory();
				break;
			case 3:
				searchByTitle();
				break;
			case 4:
				return;
			}
		}
	}
	public BookInventory inventoryDetails() {
		Scanner scanner=new Scanner(System.in);
		BookInventory bookInventory=new BookInventory();
		System.out.println("Enter Book Inventory Title : ");
		bookInventory.setInventoryTitle(scanner.next());
		System.out.println("Enter Book Totle Count : ");
		bookInventory.setTotaleCount(scanner.nextInt());
		System.out.println("Enter Book Available Count : ");
		bookInventory.setAvailableCount(scanner.nextInt());
		System.out.println("Enter Book Volume : ");
		bookInventory.setVolume(scanner.nextInt());
		return bookInventory;
	}
	public int displayMenu() {
		Scanner scanner=new Scanner(System.in);
		System.out.printf("...Inventory Menu...%n1)Add New Inventory %n2)List all inventory %n3)Search by Title %n4)Return To Main Menu %n");
		System.out.println("Enter your choice : ");
		int choice=scanner.nextInt();
		return  choice;
	}
	public void addNewBookInventory() {
		BookInventory bookInventory=inventoryDetails();
		BookInventoryService bookInventoryService=new BookInventoryService();
		int isBookInventoryAdded=bookInventoryService.addNewInventory(bookInventory);
		if (isBookInventoryAdded>0) {
			System.out.println("Book Inventory Added Successful.");
		} else {
			System.out.println("Book Inventory Added Unsuccessful.");
		}
		
	}
	public void listAllInventory() {
		BookInventoryService bookInventoryService=new BookInventoryService();
		List<BookInventory> bookInventoryDetails=bookInventoryService.listAllInventory();
		for(BookInventory inventoryDetails: bookInventoryDetails) {
			System.out.println(inventoryDetails);
		}
		
	}
	public void searchByTitle() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Book Inventory Title To Search : ");
		BookInventoryService bookInventoryService=new BookInventoryService();
		List<BookInventory> searchTitleDetails=bookInventoryService.searchByTitle(scanner.next());
		for(BookInventory inventoryDetails: searchTitleDetails) {
			System.out.println(inventoryDetails);
		}
		
	}

}
