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

	}
}

//
//Write a Java program to check if a given string of brackets (), {}, [] is valid using a Stack.
//Push opening brackets into the stack and pop when a matching closing bracket is found.
//If stack is empty at the end, print true, otherwise print false.
//                char top = stack.pop();
//
//                if ((ch == ')' && top != '(') ||
//                    (ch == '}' && top != '{') ||
//                    (ch == ']' && top != '[')) {
//
//                    System.out.println(false);
//                    return;
//                }
//            }
//        }
//
//        // Check remaining opening brackets
//        System.out.println(stack.isEmpty());
//    }
//}
