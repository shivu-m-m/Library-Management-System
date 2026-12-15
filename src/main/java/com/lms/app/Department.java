package com.lms.app;

public class Department {
	private int deptId;
	private String deptName;
	
	public Department() {}

	public Department(int deptid, String deptName) {
		super();
		this.deptId = deptid;
		this.deptName = deptName;
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptid) {
		this.deptId = deptid;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	
	@Override
	public String toString() {
		return "Depatment ID :"+this.deptId+" Department Name : "+this.deptName;
	}

}
