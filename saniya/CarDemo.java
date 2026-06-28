package com.saniya;
class Vehicle{
	String brand;
	Vehicle(String brand){
		this.brand = brand;
	}
}
class Car extends Vehicle{
	String model;
	 
	Car(String brand, String model) {
		super(brand);
		this.model = model;
	}
	void display() {
		System.out.println("Brand:" + brand);
		System.out.println("Model:" + model);
		
		
	}
}

public class CarDemo {
	public static void main(String[] args) {
		Car c = new Car("Tata", "Nexon");
		c.display();
	}

}
