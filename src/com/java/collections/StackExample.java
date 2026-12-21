package com.java.collections;

import java.util.SortedSet;
import java.util.Stack;
import java.util.TreeSet;

public class StackExample {

	public static void main(String[] args) {
		Stack<Integer> st = new Stack<>();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		System.out.println(st.pop());
		st.push(50);
		System.out.println(st.peek());
		st.pop();
		st.push(60);
		System.out.println(st.search(20));
		System.out.println(st);
		System.out.println(st.size());
	}

}

//1) Write a Java program that uses the Stack class to simulate an undo operation.
//Push each entered word onto the stack, then remove the most recently entered word using pop(). 
//Display the remaining words.
//Input Words: Java, SQL, HTML
//Undo: 1
//Output : [Java, SQL]
