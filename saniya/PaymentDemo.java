package com.saniya;
abstract class Payment{
	abstract void pay();
}
class UPIPayment extends Payment{
	@Override
	void pay() {
		System.out.println("Payment successftl through UPI!");
	}
}

public class PaymentDemo {
	public static void main(String[] args) {
		Payment p = new UPIPayment();
		p.pay();
	}

}
