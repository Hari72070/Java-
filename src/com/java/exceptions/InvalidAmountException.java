package com.java.exceptions;

public class InvalidAmountException extends Exception{

	public InvalidAmountException(String amount) {
		super(amount);
	}
}
