package java8problem.com.map;

import java.util.List;

public class FlatMapTest {

	public static void main(String[] args) {
		// flatmap each element produce multiple element
		
		List<List<Integer>> lists = List.of(List.of(1,2),List.of(4,6));
		List<Integer> flatList = lists.stream().flatMap(List::stream).toList();
		for(Integer fv : flatList) {
			System.out.println(fv);
		}

	}

}
