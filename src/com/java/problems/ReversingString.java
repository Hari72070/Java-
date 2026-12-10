package com.java.problems;

public class ReversingString {

	public static void main(String[] args) {

		String str = "I am Going to, rule the world";
		String[] words = str.replace(",", " ,").split("\\s+");
		for (int i = words.length - 1; i >= 0; i--) {
			System.out.print(words[i] + " ");
		}
	}
}
