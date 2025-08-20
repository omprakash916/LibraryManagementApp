package com.LibraryManagementApp.Models;

public class Members {
	int id;
	String Name;
	String MembershipValidTill;
	//int noOfBooksTaken;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getMembershipValidTill() {
		return MembershipValidTill;
	}
	public void setMembershipValidTill(String membershipValidTill) {
		MembershipValidTill = membershipValidTill;
	}
		
}
