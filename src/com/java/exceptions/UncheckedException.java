package com.java.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		try {
			System.out.println("Enter the value of A :");
			int a = scanner.nextInt();
			System.out.println("Enter the value of B :");
			int b = scanner.nextInt();
			System.out.println(a / b);
			String s = null;
			System.out.println(s.length());
		} catch (InputMismatchException e) {
			e.printStackTrace();
		} catch (ArithmeticException e) {
			System.err.println("In Catch Block!!");
			System.out.println(e.getClass());
		}catch (NullPointerException e) {
			e.printStackTrace();
		}
		System.out.println("Watashiwa Doom Dhaa!!");
		System.out.println("Good Morning!!");
		System.out.println("Have a nice day!!");
	}
}
