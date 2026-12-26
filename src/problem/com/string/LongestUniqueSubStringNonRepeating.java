package problem.com.string;

import java.util.LinkedHashMap;
import java.util.Map;


public class LongestUniqueSubStringNonRepeating {

	public static void main(String[] args) {
		String input = "abcabcbb";
		int left = 0;
		int maxLen = 0;
		int startIndex = 0;
		
		Map<Character,Integer> map =  new LinkedHashMap<>();
		map.ge
		for(int right = 0; right<input.length();right++) {
			char current = input.charAt(right);
			if(map.containsKey(current)) {
				left = Math.max(left, map.get(current)+1);
			}
			
			map.put(current, right);
			int currentln = right-left+1;
			if(currentln>maxLen) {
				maxLen = currentln;
				startIndex = left;
			}
			
		}
		String result = input.substring(startIndex, startIndex+maxLen);
		System.out.println(result);
	}

}
