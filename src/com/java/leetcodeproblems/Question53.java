package com.java.leetcodeproblems;

//Given an integer array nums, find the subarray with the largest sum, and return its sum.
//
//Example 1:
//
//Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
//Output: 6
//Explanation: The subarray [4,-1,2,1] has the largest sum 6.
//Example 2:
//
//Input: nums = [1]
//Output: 1
//Explanation: The subarray [1] has the largest sum 1.
//Example 3:
//
//Input: nums = [5,4,-1,7,8]
//Output: 23
//Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.
import java.util.Scanner;

public class Question53 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the size of the array : ");
		int size = scanner.nextInt();
		int[] arr= new int[size];
		System.out.println("Enter the array Elements : ");
		for(int i = 0; i<arr.length; i++) {
			arr[i] = scanner.nextInt();
		}
		int currentSum = 0;
		int maxSum = Integer.MIN_VALUE;
		for(int num : arr) {
			currentSum = Math.max(num , currentSum+num);
			maxSum = Math.max(maxSum , currentSum);
		}
		System.out.println(maxSum);
	}

}
