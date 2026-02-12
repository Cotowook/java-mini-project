package com.coffeshop.app.test;

import com.coffeshop.app.product.menu.MenuService;

public class MenuTest {
	private static MenuService menuService = new MenuService();

	public static void main(String[] args) {
		getListTest();
	}

	public static void getListTest() {
		System.out.println(menuService.getList().size());
	}
	
}
