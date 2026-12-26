package test.com;

public class AnagramTest {

	private static int NO_CHAR=256;
	public static void main(String[] args) {
		String s1="SILENT ".replaceAll("\\s", "");
		String s2="LI STEN".replaceAll("\\s", "");
		
		boolean result=anagram(s1,s2);
		if(result) {
			System.out.println("anagram two string "+s1 +" "+s2);
		}else {
			System.out.println("not anagram two string "+s1 +" "+s2);
		}

	}

	private static boolean anagram(String s1, String s2) {
		char [] a1=s1.toCharArray();
		char [] a2=s2.toCharArray();
		int len1=a1.length;
		int len2=a2.length;
		int count1[] = new int[NO_CHAR];
		int count2[] = new int[NO_CHAR];
		int i=0;
		if(len1!=len2) {
			return false;
		}
		for(i=0;i<len1 && i<len2;i++) {
			count1[a1[i]]++;
			count2[a2[i]]++;
		}
		for(i=0;i<NO_CHAR;i++) {
		if(count1[i]!=count2[i]) {
			return false;
		}
	   }
		return true;
	}

}
