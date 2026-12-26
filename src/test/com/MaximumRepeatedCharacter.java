package test.com;

import java.util.HashMap;
import java.util.Map;

public class MaximumRepeatedCharacter {

	public static void main(String[] args) {
		String s = "Shailesh kumar Chaudhary";
		s = s.replaceAll("\\s", "").toLowerCase();
		System.out.println("string  : " + s);
		int n = s.length();
		Map<Character, Integer> mp = new HashMap<>();
		int count = 0;
		for (int i = 0; i < n; i++) {
			char c = s.charAt(i);
			count = 1;
			if (mp.containsKey(c)) {
				count=mp.get(c);
				mp.put(c, ++count);
			} else {
				mp.put(c, count);
			}
		}
		System.out.println(mp);
		int max=0;
		char ch=' ';
		for(Map.Entry<Character, Integer> hm:mp.entrySet()) {
			
			if(hm.getValue()>max) {
				max=hm.getValue();
				ch=hm.getKey();
			}
		}
        System.out.println(" key : "+ch+" value :"
        		+max );
	}

}
