package com.lms.app;

import java.sql.Date;

public class ReturnBook {
	private int returnId;
	private int issueId;
	private Date returnDate;
	private double fineAmount;
	private int errorCode;
	
	
	public ReturnBook() {}
	public ReturnBook(int returnId, int issueId, Date returnDate, double fineAmount) {
		super();
		this.returnId = returnId;
		this.issueId = issueId;
		this.returnDate = returnDate;
		this.fineAmount = fineAmount;
	}
	public int getReturnId() {
		return returnId;
	}
	public void setReturnId(int returnId) {
		this.returnId = returnId;
	}
	public int getIssueId() {
		return issueId;
	}
	public void setIssueId(int issueId) {
		this.issueId = issueId;
	}
	public Date getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}
	public double getFineAmount() {
		return fineAmount;
	}
	public void setFineAmount(double fineAmount) {
		this.fineAmount = fineAmount;
	}
	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
	@Override
	public String toString() {
		return "Return ID : "+this.returnId+" Issue Id : "+this.issueId+" Return Date : "+this.returnDate+" Fine Amount : "+this.fineAmount;
	}
	
	

}
