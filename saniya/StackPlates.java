package com.saniya;
import java.util.Stack;

public class StackPlates {
	public static void main(String[] args) {
		Stack<Integer> plates = new Stack<>();
		plates.push(101);
		plates.push(102);
		plates.push(103);
		plates.push(104);
		plates.push(105);
		
		plates.pop();
		plates.pop();
		
		System.out.println("Remaining:" + plates);
		
	}

}
