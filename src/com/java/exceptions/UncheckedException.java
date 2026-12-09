package com.java.exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int arr[] = {10,20};
//		System.out.println("enter a");
//		int a = scanner.nextInt();
//		System.out.println("enter b:");
//		int b = scanner.nextInt();
//		System.out.println(a/b);
		try {
			System.out.println("Enter the value of A :");
			int a = scanner.nextInt();
			System.out.println("Enter the value of B :");
			int b = scanner.nextInt();
			System.out.println(a / b);
//			String s = null;
//			System.out.println(s.length());
			System.out.println(arr[3]);
		} catch (InputMismatchException e) {
			e.printStackTrace();
		} catch (ArithmeticException e) {
			System.err.println("In Catch Block!!");
			e.printStackTrace();
		}catch (NullPointerException e) {
			e.printStackTrace();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("Watashiwa Doom Dhaa!!");
		System.out.println("Good Morning!!");
		System.out.println("Have a nice day!!");
	}
}
