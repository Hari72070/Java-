package com.java.problems;

import java.util.ArrayList;
import java.util.List;

public class RemovingNumber {

	public static void main(String[] args) {
		List<Integer> jersyNumbers = new ArrayList<>();
		System.out.println(jersyNumbers.size());// 0

		jersyNumbers.add(18);
		jersyNumbers.add(45);
		jersyNumbers.add(33);
		jersyNumbers.add(8);
		jersyNumbers.add(10);
		jersyNumbers.add(99);
		jersyNumbers.add(77);
		jersyNumbers.add(3, 7);//
//		jersyNumbers.add(22, 10);//

		jersyNumbers.remove(Integer.valueOf(18));

		System.out.println(jersyNumbers);
	}

}


// I am Going to, rule the world
// world the rule ,to going am I

// Constructs an empty list with an initial capacity of ten.
		// 45 33 8 7 10 99 77


