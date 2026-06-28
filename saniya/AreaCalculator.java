package com.saniya;
import java.util.Scanner;

public class AreaCalculator {
	public void area(int side) {
		int squareArea = side*side;
		System.out.println("Area of square =" + squareArea);
	}

	public void area(int length, int breadth) {
		int rectangleArea = length*breadth;
		System.out.println("Area of Rectangle=" + rectangleArea);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AreaCalculator obj = new AreaCalculator();
		System.out.println("Enter side of square:");
		int side = sc.nextInt();
		System.out.println("Enter length of rectangle:");
		int length = sc.nextInt();
		System.out.println("Enter breadth of rectangle:");
		int breadth = sc.nextInt();
		
		obj.area(side);
		obj.area( length,breadth);
		
		sc.close();
	}
}
