package com.lms.app;
import java.sql.Date;

public class BookIssue {
	private int issuedId;
	private int bookId;
	private int bookInventoryId;
	private String userId;
	private Date issueDate;
	private Date dueDate;
	private boolean issueStatus;
	
	public BookIssue() {}
	public BookIssue(int issueId,int bookId,int bookInventoryId,String userId,Date issueDate,Date dueDate,boolean issueStatus) {
		this.issuedId=issueId;
		this.bookId=bookId;
		this.bookInventoryId=bookInventoryId;
		this.userId=userId;
		this.issueDate=issueDate;
		this.dueDate=dueDate;
		this.issueStatus=issueStatus;
	}
	public int getIssuedId() {
		return issuedId;
	}
	public void setIssuedId(int issuedId) {
		this.issuedId = issuedId;
	}
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public int getBookInventoryId() {
		return bookInventoryId;
	}
	public void setBookInventoryId(int bookInventoryId) {
		this.bookInventoryId = bookInventoryId;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public Date getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}
	public Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	public boolean isIssueStatus() {
		return issueStatus;
	}
	public void setIssueStatus(boolean issueStatus) {
		this.issueStatus = issueStatus;
	}
	@Override
	public String toString() {
		return "Issue ID :"+this.getIssuedId()+" Book Id : "+this.bookId+" User ID : "+this.userId+" Book Inventory ID : "+this.bookInventoryId+" Issue Date : "+this.getIssueDate()+" Due Date : "+this.getDueDate()+"Issue Status : "+this.issueStatus;
	}
	

}
