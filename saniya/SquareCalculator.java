package com.saniya;

public class SquareCalculator {
	// Method to calculate square
	int square(int n) {
		return n*n;
		
	}
	public static void main(String[] args) {
		SquareCalculator calc = new SquareCalculator();
		int num = 5;
		int result = calc.square(num);
		
		System.out.println("square of" +num +"is" + result);
	}

}
