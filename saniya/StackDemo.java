package com.saniya;

import java.util.Stack;

public class StackDemo {
	

	public static void main(String[] args) {


	
	
	
	
	Stack<String> Books = new Stack<String>();
	
	//Add books
	Books.add("maths");
	Books.add("english");
	Books.add("history");
	
	System.out.println("Books in Stack:" + Books);
	
	//Top book
	System.out.println("Top Books:" + Books.peek());
	
	//Remove books
	System.out.println("Remove Book:" + Books.pop());
	System.out.println("Remove Book:" + Books.pop());
	
	//Remaining books
	System.out.println("remaining Books:" + Books);
	
	}
}
