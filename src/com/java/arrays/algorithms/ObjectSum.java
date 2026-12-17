package com.java.arrays.algorithms;

public class ObjectSum {

	public static void main(String[] args) {
		Object[] obj = { 10, 20, new Object[] { 10, 20, 30 }, new Object[] { 45, 50, 60, 70 } };
		int sum = 0;
		for (Object o : obj) {
			if (o instanceof Integer) {
				sum = sum + (Integer) o;
			} else if (o instanceof Object[]) {
				for (Object x : (Object[]) o) {
					sum = sum + (Integer) x;
				}
			}
		}
		System.out.println(sum);
	}

}
