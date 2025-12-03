package com.learn.util;


public class RegisterUtil {
	
	public static String validateRequest(String username,String password, String email) {

		
		if(username.isBlank() || password.isBlank() || email.isBlank()) {
			return "Registration fields should not be blank";
		}
		
		return null;
	}
}
