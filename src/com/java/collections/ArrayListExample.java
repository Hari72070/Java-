package com.java.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListExample {

    public static void main(String[] args) {

        Collection<Integer> numbers = new ArrayList<>();
        
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(10);
        numbers.add(10);
        numbers.add(10);
        numbers.add(10);
        numbers.add(10);
        
        System.out.println(numbers);
        
        Collection<String> string = new ArrayList<String>(); 
        string.add("Harinadh");
        string.add("LKJHGFDSA");
        string.add("LKJHGFDSA");
        string.add("LKJHGFDSA");
       
        System.out.println(string);
	}

}
//
//Write a Java Program to Create an object for Arraylist using Collection Reference and Add multiple data of integers and strings and display them in console
