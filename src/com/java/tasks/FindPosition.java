package com.java.tasks;

import java.util.Arrays;
import java.util.Scanner;

public class FindPosition {

	public static void main(String[] args) {
		int arr[] = {4,5,7,1,3};
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the K'th largest element you want to find : ");
		int k = scanner.nextInt();
		for(int i = 0; i<arr.length-1; i++) {
			for(int j= 0; j<arr.length-i-1; j++) {
				if(arr[j]<arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1] ;
					arr[j+1] = temp;
				}
			}
		}
		System.out.println("Arrays after sorting : ");
		System.out.println(Arrays.toString(arr));
		scanner.close();
		for(int i = 0; i<arr.length; i++) {
			if(k-1 == i) {
				System.out.println("The " +k + "'rd highest element is " + arr[i]);
			}
		}
	}

}

//1.Write a Java Program to find the K’th largest element in given integer array?
//int[] a={4,5,7,1,3}
//int k=3
//output:-4
