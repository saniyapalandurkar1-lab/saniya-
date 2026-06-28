package com.saniya;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> names = new LinkedHashSet<>();
		names.add("Aditya");
		names.add("Rahul");
		names.add("Rehan");
		names.add("Aditya");
		names.add("Rehan");
		System.out.println(names);
	}
	

}



