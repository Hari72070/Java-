package com.java.exceptions;

public class ArrayIndexOutOfBounds {

	public static void main(String[] args) {
		int arr[] = new int[3];
		try {
			System.out.println("Watashiwa Doom dhaaaaa!!!");
			arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
		System.out.println("Watashiwa Doom Dhaa!!");
		System.out.println("Good Morning!!");
		System.out.println("Have a nice day!!");
	}

}
