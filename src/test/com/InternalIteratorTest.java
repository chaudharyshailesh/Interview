package test.com;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InternalIteratorTest {

	public static void main(String[] args) {
		List<String> l3 = new ArrayList<String>();
		l3.add("first");
		l3.add("second");
		l3.add("third");
		l3.add("fouth");
		l3.add("fith");
		l3.add("sixth");
		String list=l3.stream().reduce((s1, s2) -> s1 += " ;" + s2).get();
		System.out.println(list);
		List<String> test3 = new ArrayList<String>();
		try {
			l3.stream().filter(s -> {
				
				test3.add(s);
				return true;
			}).forEach(System.out::println);
		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("!!! ");
			System.out.println(test3.stream().reduce((s1, s2) -> s1 += " ;" + s2).get());

		}
	}
}
