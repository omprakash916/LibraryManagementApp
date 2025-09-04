package com.LibraryManagementApp.Models;

public class Registry {
	
	int RegistryId;
	String BookId;
	String MemberId;
	String IssueDate;
	String ReturnDate;
	
	public int getRegistryId() {
		return RegistryId;
	}
	public void setRegistryId(int registryId) {
		RegistryId = registryId;
	}
	public String getBookId() {
		return BookId;
	}
	public void setBookId(String bookId) {
		BookId = bookId;
	}
	public String getMemberId() {
		return MemberId;
	}
	public void setMemberId(String memberId) {
		MemberId = memberId;
	}
	public String getIssueDate() {
		return IssueDate;
	}
	public void setIssueDate(String issueDate) {
		IssueDate = issueDate;
	}
	public String getReturnDate() {
		return ReturnDate;
	}
	public void setReturnDate(String returnDate) {
		ReturnDate = returnDate;
	}
	

}
