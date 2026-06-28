package com.saniya;
import java.util.Vector;

public class VectorEmployee {
	public static void main(String[] args) {
		Vector<String> employees = new Vector<>();
		employees.add("Rahul");
		employees.add("Priya");
		employees.add("Amit");
		employees.add("Neha");
		employees.add("Karan");
		
		boolean exists = employees.contains("Amit");
		System.out.println("Empolyee Amit exists:" + exists);
	}

}
