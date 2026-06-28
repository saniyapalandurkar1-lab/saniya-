package com.saniya;

	


public class LargestNumber {
	
		int findLargest(int a, int b) {
			if(a > b)
			return a;
			else 
				return b;
				
		}
	
		
	public static void main(String[] args) {
		LargestNumber obj = new LargestNumber();
		int result = obj.findLargest(10,20);
		System.out.println("Largest Number is" + result);
	}
	
		
	

}
