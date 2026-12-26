package test.com;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MakeLongestPalidrome {

	public static void main(String[] args) {
		String str = "abccccddd";
		int longestPalidrome = longestPalidromes(str);
		System.out.println(" Longest Palidrome : "+longestPalidrome);
	
		
	    

	}

	private static int longestPalidromes(String str) {
		
		Map<Character, Integer> map = new HashMap<>();
		int ans = 0;
		
		for(int i=0; i<str.length();i++) {
			map.put(str.charAt(i), map.getOrDefault(str.charAt(i),0)+1);
		}
		Iterator<Map.Entry<Character, Integer>> itr = map.entrySet().iterator();
		while(itr.hasNext()) {
			Map.Entry<Character, Integer> map_itr = itr.next();
			ans += (map_itr.getValue()/2)*2;
			
		}
		if(ans<str.length()) {
			ans+=1;	
		}
		
		return ans;
	}
}
