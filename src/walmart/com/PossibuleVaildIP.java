package walmart.com;

import java.util.ArrayList;
import java.util.List;

public class PossibuleVaildIP {
	/*Given a string `s` containing only digits, return all possible valid IP address combinations.
	 
	An IP address consists of exactly four integers (segments) separated by dots `A.B.C.D`, where each segment:
	- is in the range [0, 255]
	- has no leading zeros unless the segment is exactly `0`
	 
	Examples:
	 
	Input: `"255678166"`
	Output: `["25.56.78.166", "255.6.78.166", "255.67.8.166", "255.67.81.66"]`
	 
	Input: `"25505011535"`
	Output: `[]`
	*/

	public static void main(String[] args) {
		
		String input = 	"255678166";
		
		List<String> result = restoreIpAddress(input);
		for(String val : result) {
			System.out.println(val);
		}
		
	}

	private static List<String> restoreIpAddress(String s) {
		List<String> result = new ArrayList<>();
		if(s == null || s.length()<4 || s.length()>12) {
			return result;
		}
		backtracking(s, 0, new ArrayList<>(), result);
		return result;
	}

	private static void backtracking(String s, int startIndex, List<String> currentSegments, List<String> result) {
		
		if(currentSegments.size()==4) {
			if(startIndex==s.length()) {
				result.add(String.join(".", currentSegments));
			}
			return;
		}
		for(int len=1; len<=3; len++) {
			if(startIndex+len>s.length()) {
				break;
			}
			String segment = s.substring(startIndex, startIndex+len);
			if(isValid(segment)) {
				currentSegments.add(segment);
				backtracking(s, startIndex+len,currentSegments, result);
				currentSegments.remove(currentSegments.size()-1);
			}
		}
		
	}

	private static boolean isValid(String segment) {
		if(segment.length()>1 && segment.charAt(0)=='0') {
			return false;
		}
		int val = Integer.parseInt(segment);
		return val>0 && val<=255;
	}

}
