package test.com;

import java.util.Scanner;

public class LongestPalindromTest {

	public static void main(String[] args) {
		System.out.println("Enter String ");
		Scanner sc=new Scanner(System.in);
		String input=sc.nextLine();
		String result=checkPalindrom(input);
		String result1=checkBootForcePalindrom(input);
		System.out.println("Longest palindrome broteforce result : "+result1);
		System.out.println("Longest palindrome optimize result : "+result);
		sc.close();
		
	}

	private static String checkPalindrom(String input) {
		if(input.isEmpty())
			return "Please Enter Proper String";
		if(input.length()==1)
			return input;
		String longestString=input.substring(0, 1);
		for(int i=0;i<input.length();i++) {
			//odd
			String temp=CheckSubstring(input, i,i);
			if(longestString.length()<temp.length()) {
				longestString=temp;	
			}
			//even
			temp=CheckSubstring(input, i,i+1);
			if(longestString.length()<temp.length()) {
				longestString=temp;	
			}
		}
		return longestString;
	}

	private static String CheckSubstring(String input, int statrt, int end) {
		while(statrt>=0 && end<input.length() && input.charAt(statrt)==input.charAt(end)) {
			statrt--;
			end++;
		}
		return input.substring(statrt+1, end);
	}
	
	private static String checkBootForcePalindrom(String input) {
		String maximum=input.substring(0, 1);
		for(int i=0;i<input.length();i++) {
			for(int j=i+1;j<=input.length();j++) {
				String temp=input.substring(i, j);
				boolean flag=checkPalidrome(temp);
				if(flag) {
					if(temp.length()>maximum.length()) {
						maximum=temp;
					}
				}
			}
		}
		return maximum;
 
	}

	private static boolean checkPalidrome(String result) {
		int len=result.length();
		for(int i=0;i<len/2;i++) {
			if(result.charAt(i)!=result.charAt(len-1-i)) {
				return false;
			}
		}
		return true;
	}

	
}
