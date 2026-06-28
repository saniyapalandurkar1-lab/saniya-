package com.saniya;

interface ATM1{
	void withdraw();
}
 class Axis  implements ATM1{
	@Override
	public void withdraw() {
		System.out.println("Money withdrawn successfully");
	}
}

public class InterfaceDemo {
	public static void main(String[] args) {
		Axis a = new Axis();
		a.withdraw();
	}

}
