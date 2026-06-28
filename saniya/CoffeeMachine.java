package com.saniya;
class Boilwater extends Thread{
	

	public void run() {
		System.out.println("Boilling Water");
		try {
			Thread.sleep(5000);
		}
			
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		System.out.println("water is ready.\n");
	}
}
class Boilmilk extends Thread{
	public void run() {
		System.out.println("Boiling milk");
		try {
		Thread.sleep(5000);
		} catch (InterruptedException e)	{
			e.printStackTrace();
		}
		System.out.println("milk is ready.\n");
	
}
	class Grindcoffee extends Thread{
		public void run() {
			System.out.println("Grind coffee Beans");
			try {
				Thread.sleep(5000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("coffee powder is ready.\n");
		}
	}

public class CoffeeMachine {
	public static  void main(String[] args) {
		Boilwater water = new Boilwater();
		Boilmilk milk = new Boilmilk();
		Grindcoffee coffee = new Grindcoffee();
		water.start();
		try {
			water.join();
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
		milk.start();
		try {
			milk.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		coffee.start();
		
		try {
			coffee.join();
			
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("coffee is ready!");
		
	}
}
}

