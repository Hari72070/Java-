package com.java.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HahMapDuplicates {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Harinadh");
		map.put(2, "RohitSharma");
		map.put(3, "ViratKohli");
		map.put(4, "RohitSharma");
		map.put(5, "Bumrah");
		map.put(6, "Dhoni");
		map.put(7, "Harinadh");
		map.put(8, "SKY Dada");
		map.put(9, "QDK");
		Set<Entry<Integer, String>> entries = map.entrySet();
		Set<String> uniqueValues = new HashSet<>();
		System.out.println("Duplicate Values are :");
		for (Entry<Integer, String> ente : entries) {
			String value = ente.getValue();

			if (!uniqueValues.add(value)) {
				System.out.println(value);
			}
		}
	}
}
//.Write a Java program to find duplicate values in a HashMap.