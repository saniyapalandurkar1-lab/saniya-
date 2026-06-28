package com.saniya;
class Shape{
	Shape(){
		System.out.println("Shape Constructor");
	}
}
class Rectangle extends Shape{
	Rectangle(){
		System.out.println("Rectangle Constructor");
	}
}

public class ShapeDemo {
	public static void main(String[] args) {
		Rectangle r = new Rectangle();
	}

}
