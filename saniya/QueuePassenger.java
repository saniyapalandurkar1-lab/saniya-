package com.saniya;
import java.util.LinkedList;
import java.util.Queue;

public class QueuePassenger {
	public static void main(String[] args) {
		Queue<String> passengers = new LinkedList<>();
		
		passengers.add("Rahul");
		passengers.add("Priya");
		passengers.add("Amit");
		passengers.add("Neha");
		passengers.add("Karan");
		
		System.out.println("total passengers:" + passengers.size());
		passengers.poll();
		System.out.println("remaining passengers:" + passengers);
		
	}

}
