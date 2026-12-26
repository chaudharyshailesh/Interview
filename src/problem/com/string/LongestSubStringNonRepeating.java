package problem.com.string;

import java.util.HashSet;
import java.util.Set;

public class LongestSubStringNonRepeating {

	public static void main(String[] args) {
		String str = "abcabcbb";
		Set<Character> window = new HashSet<>();
		int r=0,l=0, maxln=0;
		int startIndex=0;
		while(r<str.length()) {
			if(!window.contains(str.charAt(r))) {
				window.add(str.charAt(r));
				if(r-l+1>maxln) {
					maxln = r-l+1;	
				    startIndex=l;
				}
				r++;
			}else {
				window.remove(str.charAt(l));
				l++;
			}
		}
		System.out.println("maximum length : "+maxln);
		System.out.println(str.substring(startIndex, startIndex+maxln));
	}

}
