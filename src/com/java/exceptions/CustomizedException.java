package com.java.exceptions;

import java.util.Scanner;

public class CustomizedException {

	public static void main(String[] args) throws InvalidPatientIdException, InvalidReasonException,
									InvalidAmountException {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the name of the patient :");
		String name = scanner.next();
		System.out.println("Enter the patient id : ");
		String id = scanner.next();
		if (id == null) {
			throw new InvalidPatientIdException("please enter a valid id");
		} else {
			System.out.println("Enter the reason for admiting : ");
			String reason = scanner.next();
			if (reason == null) {
				throw new InvalidReasonException("Please enter a valid reason for admitting !!");
			} else {
				System.out.println("Enter the amount to be payable : ");
				double amount = scanner.nextInt();
				if(amount <= 0) {
					throw new InvalidAmountException("Please Enter the amount ");
				}
			}
		}

	}
}

//
//2. ⁠Write a Java Program To Create An Hospital Portal that accept patient id, reason for sickness , amountToPay
//-If id is not given throw InvalidPatientIdException 
//-if reason is null throw InvalidReasonException
//-if Amount is negitive or Zero Throw InvalidAmountException