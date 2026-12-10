package com.java.exceptions;

import java.util.Scanner;

public class Task10Exceptions {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Please enter your Vehicle registration number : ");
		String vehNum = scanner.next();
		
		System.out.println("Please enter your age : ");
		int age = scanner.nextInt();
		
		System.out.println("Please enter your  License number : ");
		String licNum = scanner.next();
		
		System.out.println("Does the qualified the test : ");
		boolean status = scanner.nextBoolean();
		
		System.out.println("Please enter the amount : ");
		double amount = scanner.nextDouble();
		
	}

}


//1.Write a Java Program to complete below requirements 
//
//a) create a class as VechileRegistration and take variables as customerAge, licenseNumber, isDriveTestQualified , amount 
//
//b) Ask Every field data from console using Scanner class 
// Check every data If data is not found throw corresponding exceptions 
//
//c) if licence number length is below than 8 throw InvalidLicenseNumberException 
//
//d) if age is less than 18 throw InvalidAgeForRegistratonException 
//
//e) ask customer to is he qualified test or not if not qualified throw DrivingTestNotQualifiedException 
//
//f) if amount is below than 1500 throw InsufficientAmountException 
//
//
//If all are given correctly display message as Registration successful