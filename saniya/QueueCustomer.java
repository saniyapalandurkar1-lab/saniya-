package com.saniya;
import java.util.LinkedList;
import java.util.Queue;

public class QueueCustomer {
	public static void main(String[] args) {
		Queue<String> customers = new LinkedList<>();
		customers.add("Rahul");
		customers.add("Priya");
		customers.add("Amit");
		customers.add("Neha");
		customers.add("Karan");
		System.out.println("First Customer:" + customers.peek());
		customers.poll();
		System.out.println("Update Queue:" + customers);
		
	}

}
