package com.java.exceptions;

import java.util.Scanner;

public class Exceptions {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		Scanner scanner = new Scanner(System.in);
		try {
			System.out.println("Enter a string : ");
			String A = scanner.next();
			System.out.println("Enter b string : ");
			String B = scanner.next();
			int a = Integer.parseInt(A);
			int b = Integer.parseInt(B);
			System.out.println(a/b);
			System.out.println("Enter the index element you want to find : ");
			int index = scanner.nextInt();
			System.out.println("Element is found : " + arr[index]);
		}catch(NumberFormatException e) {
			e.printStackTrace();
		}
		catch (ArithmeticException e) {
			e.printStackTrace();
		}
		catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
		System.out.println("Happy Nation!!");
	}
}

//Create an integer array containing 5 elements.
//Ask the user to enter an array index and display the element at that index.
//Handle ArrayIndexOutOfBoundsException if the index is invalid.

//1.Create a Java program that performs the following operations:
//Ask the user to enter two numbers as Strings.
//Convert the Strings into integers using Integer.parseInt().
//Divide the first number by the second number.
//Handle ArithmeticException if the second number is 0.
//If the user enters an invalid number while converting the String to an integer, handle NumberFormatException.
//Use separate catch blocks for all three exceptions.