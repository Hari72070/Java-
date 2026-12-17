package com.java.collections;

import java.util.Scanner;
import java.util.Stack;

public class Tak1712 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter the String : ");
		String str = scanner.next();
		Stack<Character> s = new Stack<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch == '(' || ch == '{' || ch == '[') {
				s.push(ch);
			} else if (ch == ')' || ch == '}' || ch == ']') {
				if (s.isEmpty()) {
					System.out.println(false);
					return;
				}
				char top = s.pop();
				if ((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '[')) {

					System.out.println(false);
					return;
				}
			}
		}

		System.out.println(s.isEmpty());
		Object[] obj = { 10, 20, new Object[] { 10, 20, 30 }, new Object[] { 10, 20, 30 } };
		System.out.println(obj[2].getClass());
	}
}
