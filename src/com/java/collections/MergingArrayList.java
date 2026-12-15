package com.java.collections;

import java.util.ArrayList;
import java.util.List;

public class MergingArrayList {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();
		l1.add(1);
		l1.add(3);
		l1.add(5);
		
		l2.add(2);
		l2.add(4);
		l2.add(6);
		
		List<Integer> list = new ArrayList<>(l1);
		list.addAll(l2);
		System.out.println(list);
		for(int i = 0; i<list.size(); i++) {
			for(int j=i+1; j<list.size(); j++) {
				if(list.get(i)>list.get(j)) {
					int temp = list.get(i);
					list.set(i, list.get(j));
					list.set(j, temp);
					
				}
			}
		}
		System.out.println(list);
		int max = Integer.MIN_VALUE;
		for(int i=0; i<list.size();i++) {
			if(list.get(i)>max) {
				max = list.get(i);
			}
		}
		System.out.println(max);
	}

}


//Java:-
//
//1.You have two sorted lists of student roll numbers. You need to merge them into one single list and sort it.
//
//Task:
//1. Create list1 = [1, 3, 5]
//2. Create list2 = [2, 4, 6]
//3. Merge both into a new ArrayList called merged
//
//4. Print the final list as sorted