package com.saniya;

import java.util.HashMap;

public class HashMapDemo {
	public static void main(String[] args) {
		HashMap<Integer, String> names = new HashMap<Integer, String>();
		names.put(101, "Aditya");
		names.put(102, "Arjun");
		names.put(103, "Rahul");
		names.put(104, "Aditya");
		names.put(104, "Vaibhav");
		
		System.out.println(names);
	}

}
