package problem.com.general;

import java.util.HashMap;
import java.util.Map;

public class SmallestContainEachCharacterSubString {

	public static void main(String[] args) {
		String name="shaileshkumarchaudhary";
		int max=maxNonRepeatedChar(name);
		System.out.println("max :"+max);

	}

	private static int maxNonRepeatedChar(String name) {
		Map<Character,Integer> map=new HashMap<>();
		int left=0,right=0;
		int n=name.length();
		int maxl=0;
		while(right<n) {
			if(map.containsKey(name.charAt(right))) {
				left=Math.max(map.get(name.charAt(right))+1, left);
			}
				map.put(name.charAt(right), right);
				maxl=Math.max(maxl, right-left+1);
				right++;
		}
		return maxl;
	}

}
