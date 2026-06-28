package com.saniya;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
	public static void main(String[] args) {
		Queue<String> queue = new LinkedList<>();
		queue.add("Rahul");
		queue.add("Sohail");
		queue.add("Amit");
		
		System.out.println(queue);
				
	}

}
