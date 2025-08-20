package com.LibraryManagementApp.Services;

import com.LibraryManagementApp.Models.Members;

public class UserService {
	
	private Members member = null;
	
    public Members getMember() {
		return member;
	}

	public void setMember(Members member) {
		this.member = member;
	}
	
	public void GetAllMembers() {
		
	}

	public void Validation(Members member) {
 	   //member.isValid();
    }
}
