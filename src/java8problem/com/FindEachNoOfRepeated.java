package java8problem.com;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindEachNoOfRepeated {

	public static void main(String[] args) {
		String name="Shailesh";
		//java 8 by using stream
		Map<Character,Long>map=name.toLowerCase().chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(map);
		
		//normal flow
		char [] ch=name.toUpperCase().toCharArray();
		Map<Character,Integer> nmap=new HashMap<>();
		for(int i=0;i<ch.length;i++) {
			if(nmap.containsKey(ch[i])) {
				nmap.put(ch[i], (nmap.get(ch[i])+1));
			}else {
				nmap.put(ch[i], 1);
			}
			
		}
		System.out.println(">>>>>>>>>>>>>>>>>>>");
		System.out.println(nmap);
	}

}
