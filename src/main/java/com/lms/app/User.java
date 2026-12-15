package com.lms.app;

public class User {
	private String userId;
	private String name;
	private int deptId;
	private long phoneNumber;
	public enum UserType{Student,Staff}
	private UserType type;
	public enum UserStatus{Active,Deactive}
	private UserStatus userStatus;
	
	
	public User() {}
	
	public User(String userId,String name,int deptId,long phoneNumber,String type,String status) {
		this.userId=userId;
		this.name=name;
		this.deptId=deptId;
		this.phoneNumber=phoneNumber;
		this.type=UserType.valueOf(type);
		this.userStatus=UserStatus.valueOf(status);
	}
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public long getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public UserType getType() {
		return type;
	}
	public void setType(String type) {
		this.type = UserType.valueOf(type);
	}
	
	public UserStatus getUserstatus() {
		return userStatus;
	}

	public void setUserstatus(String userstatus) {
		this.userStatus = UserStatus.valueOf(userstatus);
	}

	@Override
	public String toString() {
		return "User ID :"+this.getUserId()+" Name : "+this.getName()+" Department ID : "+this.getDeptId()+" Phone Number : "+this.getPhoneNumber()+" User Type : "+this.getType()+" User Status : "+this.userStatus ;
	}
}
