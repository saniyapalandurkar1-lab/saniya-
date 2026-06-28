package com.saniya;
import java.util.LinkedList;

public class LinkedListMobile {
	public static void main(String[] args) {
		LinkedList<String> brands = new LinkedList<>();
		brands.add("Samsung");
		brands.add("Apple");
		brands.add("OnePlus");
		brands.add("Xiaomi");
		
		System.out.println("First Brand:" + brands.getFirst());
		System.out.println("Last Brand:" + brands.getLast());
		System.out.println("Mobile Brand List:" + brands);
	}

}
