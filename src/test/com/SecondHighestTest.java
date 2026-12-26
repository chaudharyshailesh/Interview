package test.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondHighestTest {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(12,44,76,1,8,9,9));

		int highest = arr.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList()).get(2-1);
		System.out.println(" 2nd highest value: "+highest);
		Optional<Integer> second=arr.stream().sorted(Comparator.reverseOrder()).limit(2).skip(1).findFirst();
		second.ifPresent(System.out::println);
		int hig = arr.stream().sorted((a,b)->b.compareTo(a)).collect(Collectors.toList()).get(1);
		System.out.println("2nd higest value : "+hig);
		arr.stream().sorted((a,b)->a.compareTo(b)).collect(Collectors.toList()).forEach(System.out::print);
		long count=arr.stream().distinct().count();
		System.out.println("count  : "+count);
		arr.stream().distinct().forEach(System.out::println);
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
		int result = numbers
		  .stream()
		  .reduce(0, (subtotal, element) -> subtotal + element);
		System.out.println("result "+result);
		
		List<String> letters = Arrays.asList("a", "b", "c", "d", "e");
		String result1 = letters
		  .stream()
		  .reduce("", (partialString, element) -> partialString + element);
		System.out.println("result1 : "+result1);
		
		List<String> lett = Arrays.asList("a", "b", "c", "a", "b", "c","d", "e");
		Map<String,Long> m=lett.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println("Character : "+m);
	}

}
