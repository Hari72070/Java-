package com.java.exceptions;

public class InvalidPatientIdException extends Exception {
	
	public InvalidPatientIdException(String reason){
		super(reason);
	}

}
