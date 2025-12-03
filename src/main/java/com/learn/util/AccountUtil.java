package com.learn.util;

public class AccountUtil {
	
	public static String validateRequest(String username,String password) {
		
		if(username.isBlank() || password.isBlank()) {
			return "username Or password should not be blank";
		}
		
		return null;
	}
}