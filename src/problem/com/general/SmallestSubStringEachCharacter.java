package problem.com.general;

public class SmallestSubStringEachCharacter {

	public static void main(String[] args) {
		String name="shaileshkumarchaudhary";
		int minLenEachChar=checkSmallestSubStringContainEachChar(name,name.length());
        System.out.println("minLenEachChar : "+minLenEachChar);
	}

	private static int checkSmallestSubStringContainEachChar(String name, int length) {
		
		int minLength=length;
		int max_distinct_char=maxDistinctChar(name,length);
		System.out.println("max_distinct_char: "+max_distinct_char);
		for(int i=0;i<length-1;i++) {
			for(int j=i+1;j<=length;j++) {
				String subString=name.substring(i, j);
				int subLen=subString.length();
				int sub_distinct_char=maxDistinctChar(subString,subLen);
				if(subLen<minLength&& sub_distinct_char==max_distinct_char) {
				System.out.println(subString);
				minLength=subLen;
				}
			}
		}
		return minLength;
	}

	private static int maxDistinctChar(String name, int length) {
		int no_char=256;
		int [] count=new int[no_char];
		for(int i=0;i<length;i++) {
			count[name.charAt(i)]++;
		}
		int max_distinct=0;
		for(int i=0;i<no_char;i++) {
			if(count[i]!=0) {
				max_distinct++;
			}
		}
		return max_distinct;
	}

}
