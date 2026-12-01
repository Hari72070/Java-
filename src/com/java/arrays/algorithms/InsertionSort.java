package com.java.arrays.algorithms;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int arr[] = {4,7,6,1,5,9,8};
		int temp;
		for(int i = 1; i<arr.length; i++) {
			temp = arr[i];
			int j = i;
			while(j>0 && arr[j-1] >temp) {
				arr[j] = arr[j-1];
				j--;
			}
			arr[j]= temp ;
		}
		System.out.println(Arrays.toString(arr));
	}

}
