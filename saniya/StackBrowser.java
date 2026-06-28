package com.saniya;
import java.util.Stack;

public class StackBrowser {
	public static void main(String[] args) {
		Stack<String> history = new Stack<>();
		history.push("google.com");
		history.push("youtube.com");
		history.push("Wikipedia.org");
		history.push("github.com");
		System.out.println("current page:" + history.peek());
		history.pop();
		System.out.println("Remaining History:" + history);
	}

}
