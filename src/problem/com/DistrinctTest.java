package problem.com;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistrinctTest {

	public static void main(String[] args) {
		List<String> list=Arrays.asList("shailesh","amit","amit", "thiru","thiru","jack","ashish","anitesh");
		list.forEach(m->System.out.println(m));
		List<String> list2=list.stream().filter(a->a.startsWith("a"))
				.sorted((k,l)->k.compareToIgnoreCase(l)).distinct().collect(Collectors.toList());
		System.out.println(">>>>>>>>>>>>>>>>>>>>");
		list2.forEach(m->System.out.println(m));
	
	}

}
