package test.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseStringList {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>(Arrays.asList("aaa", "fff", "bbb", "yyy"));
		/*
		 * List<String> arrayList = list.stream()
		 * .collect(Collectors.collectingAndThen(Collectors.toCollection(ArrayList::new)
		 * , lst -> { Collections.reverse(lst); return lst.stream();
		 * })).collect(Collectors.toCollection(ArrayList::new));
		 * 
		 * for (String s : arrayList) { System.out.println(s); }
		 */
		
		//List<String> arrayList = list.stream().sorted((a,b)->(-a.compareTo(b))).collect(Collectors.toList());
		List<String> arrayList = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		for(String s:arrayList) {
			System.out.println(s);
		}
	
	}
}