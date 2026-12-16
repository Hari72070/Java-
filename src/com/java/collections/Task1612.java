package com.java.collections;

import java.util.ArrayList;
import java.util.List;

public class Task1612 {

	public static void main(String[] args) {

		int num = 12345;
		List<Integer> list1 = new ArrayList<>();

		while (num > 0) {
			int temp = num % 10;
			list1.add(temp);
			num = num / 10;
		}
	}

}

//write a Java program to reverse a given number by storing its digits 
//in a LinkedList and then reversing the list manually.