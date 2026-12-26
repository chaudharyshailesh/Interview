package problem.com.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.stream.IntStream;

public class FindFirstRepeatedOccurencePostion {

	public static void main(String[] args) {
		// find fist repeating and non repeating character index
		String str = "swiss";

		for (int i = 0; i < str.length(); i++) {
			if (str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(i))) {
				System.out.println("First Repeated Index " + i + " : " + str.charAt(i));
				break;
			}
		}

		HashMap<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			map.put(str.charAt(i), map.getOrDefault(str.charAt(i), 0) + 1);
		}
	  map.entrySet().stream().filter(entry->entry.getValue()>1).findFirst().ifPresent(i->System.out.println("find first repeated character "+i.getKey()+", terms :"+i.getValue()));;
	 
	  IntStream.range(0, str.length()).filter(i->str.indexOf(str.charAt(i)) != str.lastIndexOf(str.charAt(i))).findFirst().ifPresent(i->System.out.println("find first repeated char index "+i +", character : "+str.charAt(i)));
	  
	}

}
