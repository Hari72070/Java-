package com.java.collections;

import java.util.SortedSet;
import java.util.Stack;
import java.util.TreeSet;

public class StackExample {

	public static void main(String[] args) {
		Stack<String> st = new Stack<>();
		st.push("Java");
		st.push("SQL");
		st.push("HTML");
		System.out.println(st);
		st.pop();
		System.out.println(st);
		SortedSet<Integer> set = new TreeSet<>();
		set.add(1);
		set.add(2);
		set.add(4);
		set.add(3);
		System.out.println(set);
 	}

}

//1) Write a Java program that uses the Stack class to simulate an undo operation.
//Push each entered word onto the stack, then remove the most recently entered word using pop(). 
//Display the remaining words.
//Input Words: Java, SQL, HTML
//Undo: 1
//Output : [Java, SQL]
