package com.java.arrays.algorithms;

import java.util.Arrays;

public class ThreeSteps {

	public static void main(String[] args) {

		int [] arr = {1,2,3,4,5,6,7};
		for(int i = 0; i<arr.length; i++) {
			for(int j = arr.length-1; j>0; j--) {
				arr[i] = arr[j];
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
