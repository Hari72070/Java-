package com.java.exceptions;

public class ArrayIndexOutOfBounds {

	public static void main(String[] args) {
		int arr[] = new int[3];

		System.out.println("Watashiwa Doom dhaaaaa!!!");
		try {
			arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			System.out.println(arr[5]);
		}catch(Exception sd) {
			System.out.println(sd.getLocalizedMessage());
		}
		System.out.println("Watashiwa Doom Dhaa!!");
		System.out.println("Good Morning!!");
		System.out.println("Have a nice day!!");
	}

}
