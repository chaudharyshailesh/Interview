package test.com;

public class LongestRepeatedStringTest {

	public static void main(String[] args) {
		String repat="HellloworldrldJavaJava";
		String result=lonestRepeatedWord(repat);
		System.out.println(result);

	}

	private static String lonestRepeatedWord(String repat) {
		int len=repat.length();
		String longestString=repat.substring(0, 1);
		for(int i=0;i<len;i++) {
			for(int j=i+1;j<len;j++) {
				String temp=longestString(repat.substring(i, len),repat.substring(j, len));
				if(temp.length()>longestString.length()) {
					longestString=temp;
				}
			}
		}
		return longestString;
	}

	private static String longestString(String substring, String substring2) {
		int n=Math.min(substring.length(), substring2.length());
		for(int i=0;i<n;i++) {
			if(substring.charAt(i)!=substring2.charAt(i)) {
				return substring.substring(0, i);
			}
		}
		return substring.substring(0, n);
	}

}
