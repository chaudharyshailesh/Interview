package test.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;


public class Java8TestStream {

	public static void main(String[] args) {
		List<String> list=new ArrayList<>(Arrays.asList("google","orcale","microsoft"));
		list.stream().collect(Collectors.toMap(Function.identity(), a->Function.identity()+"_"+a)).keySet().forEach(b->System.out.println(b));
		List<String> destList = new ArrayList<>(Arrays.asList("foo"));
		List<String> newList = Arrays.asList("0", "1", "2", "3", "4", "5");
		newList.parallelStream()
		       .collect(Collectors.toCollection(() -> destList));
		System.out.println(destList);
		List<String> list1 = Arrays.asList("Alice", "Bob", "Charlie");
		
        System.out.println(2>>1);

	}

}
