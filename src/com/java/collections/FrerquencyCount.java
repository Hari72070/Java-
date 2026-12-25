package com.java.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FrerquencyCount {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = scanner.next();
		
		Map<Character, Integer> map= new HashMap<>();
		
		char[] ch = str.toCharArray();
		for(char c : ch) {
//			if(map.containsKey(c)) {
//				map.put(c,map.get(c)+1);
//			}else {
//				map.put(c, 1);
//			}
			map.put(c, map.getOrDefault(c,0)+1);
		}
		System.out.println(map);
		scanner.close();
	}

}
