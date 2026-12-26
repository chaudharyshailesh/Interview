package test.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate {
	public static void main(String[] args) {
		List<String> list=new ArrayList<>(Arrays.asList("shailesh","amit","amit","jack"));
	    Set<String> set=new HashSet<>();
	    list.stream().filter(a->set.add(a)).forEach(System.out::println);
		}
}
