package com.java.arrays.algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSteps {

	public static void main(String[] args) {

		List<Integer> l = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
		int OddCount = 0;
		int EvenCount = 0;
		for(int nums : l) {
			if(nums%2 == 0) {
				EvenCount++;
			}else {
				OddCount++;
			}
		}
		System.out.println("Even Numbers Count is : " + EvenCount);
		System.out.println("Odd Numbers Count is : " + OddCount);
	}

}
