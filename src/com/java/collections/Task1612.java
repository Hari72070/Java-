package com.java.collections;

import java.util.ArrayList;
import java.util.List;

public class Task1612 {

	public static void main(String[] args) {

		int num = 12345;
		List<Integer> list1 = new ArrayList<>();

		while (num > 0) {
			int digit = num % 10;
			list1.add(digit);
			num = num / 10;
		}
		int i=0; 
		int j = list1.size()-1;
		while(i<j) {
			int temp = list1.get(i);
			list1.set(i, list1.get(j));
			list1.set(j, temp);
		}
	}

}

//write a Java program to reverse a given number by storing its digits 
//in a LinkedList and then reversing the list manually.