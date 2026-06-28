package com.saniya;
import java.util.ArrayList;

public class ArrayListDemo1 {
	public static void main(String[] args) {
		ArrayList<String> cities = new ArrayList<>();
		
		//add cities name
		cities.add("Mumbai");
		cities.add("Delhi");
		cities.add("Pune");
		cities.add("Chennai");
		cities.add("Bangalore");
		
		//display all cities
		System.out.println("cities:" + cities);
		
		//print total nuber of cities
		System.out.println("Total number of cities:" + cities.size());
				
		
	}

}
