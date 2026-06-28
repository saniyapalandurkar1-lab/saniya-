package com.saniya;
abstract class Appliance{
	abstract void start();
}
class WashingMachine extends Appliance{
	@Override
	void start() {
		System.out.println("Washing Machine has started successfully.");
	}
}

public class ApplianceDemo {
	public static void main(String[] args) {
		Appliance a = new WashingMachine();
		a.start();
	}

}
