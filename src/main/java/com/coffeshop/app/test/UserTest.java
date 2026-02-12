package com.coffeshop.app.test;

import com.coffeshop.app.user.UserDTO;
import com.coffeshop.app.user.UserService;

public class UserTest {
	private static UserService serivce = new UserService();
	public static void main(String[] args) {
		getUser();
	}

	public static void getUser() {
		UserDTO user = serivce.getDetail("admin1");

		System.out.println("user_id : " + user.getUser_id());
		System.out.println("password : " + user.getName());
		System.out.println("name : " + user.getName());
		System.out.println("role : " + user.getRole());
	}
	
}
