package test.com;

import java.util.ArrayList;
import java.util.List;

public class StringTest {
	/*
	 * string? "Java Concept Of The Day"
	 * 
	 * "aAbcd fine for the day"
	 * 
	 * 
	 * "     all this begins with the space"
	 */
	public static void main(String[] args) {
	 String input = "255678166";
	 List<String> ipAddress = buildIpAddress(input);
	 for(String ip : ipAddress) {
		 System.out.println(ip);
	 }
	
	}

	private static List<String> buildIpAddress(String input) {
		List<String> result = new ArrayList<>();
		if(input==null || input.length()<4 || input.length()>12) {
			return result;
		}
		backtracking(input, 0, new ArrayList<>(), result);
		return result;
	}

	private static void backtracking(String s, int startIndex, List<String> currentSegment, List<String> result) {
	
		if(currentSegment.size()==4) {
			if(startIndex==s.length()) {
				result.add(String.join(".", currentSegment));
			}
			return;
		}
		for(int ln = 1; ln<=3;ln++) {
			if(startIndex+ln > s.length()) {
				break;
			}
			String segment = s.substring(startIndex,startIndex+ln);
			if(isValidIpSegment(segment)) {
				currentSegment.add(segment);
				backtracking(s,startIndex+ln,currentSegment,result);
				currentSegment.remove(currentSegment.size()-1);
			}
			
		}
		
	}

	private static boolean isValidIpSegment(String segment) {
		if(segment.length()>1 && segment.startsWith("0")) {
			return false;
		}
		Integer val = Integer.parseInt(segment);
		return val>0 && val<=255;
	}
}