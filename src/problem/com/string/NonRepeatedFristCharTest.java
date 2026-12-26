package problem.com.string;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class NonRepeatedFristCharTest {

	public static void main(String[] args) {
		String name = "ebayinterview";
		Map<Character,Integer> map = new HashMap<>();
		for(int i=0; i<name.length();i++) {
			char curr=name.charAt(i);
			map.put(curr, map.getOrDefault(curr,0)+1);
		}
		Entry<Character,Integer> character=map.entrySet().stream().filter(entry ->entry.getValue()==1).findFirst().get();

		System.out.println(character.getKey());
	}

}
