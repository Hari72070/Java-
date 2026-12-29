package com.java.casestudiess;

public class CaseStudy {
	public static void main(String[] args) {
		Payment p = new UPIPayment();
		p.displayMessage();
		p.makePayment();
		System.out.println("-------------------");
		System.out.println("________________");
		p = new CreditCardPayment();
		p.displayMessage();
		p.makePayment();
		System.out.println("-------------------");
		
		p = new NetBankingPayment();
		p.displayMessage();
		p.makePayment();
	}
}

abstract class Payment {
	abstract void makePayment();

	void displayMessage() {
		System.out.println("Welcome to Payment Gateway");
		System.out.println("Processing your payment...");
	}
}

class UPIPayment extends Payment {
	@Override
	void makePayment() {
		System.out.println("Paying Via UPI..!!");
	}

}

class CreditCardPayment extends Payment {
	@Override
	void makePayment() {
		System.out.println("Paying via Credit Card..!!");
	}

}

class NetBankingPayment extends Payment {
	@Override
	void makePayment() {
		System.out.println("Paying via NetBanking..!!");
	}

}