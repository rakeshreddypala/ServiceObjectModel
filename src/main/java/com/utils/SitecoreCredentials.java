package com.utils;

public class SitecoreCredentials {
	public String emailId;
	public String password;
	
	public SitecoreCredentials(String emailId, String password) {
		super();
		this.emailId = emailId;
		this.password = password;
	}

	public String getEmailId() {
		return emailId;
	}

	public String getPassword() {
		return password;
	}

}
