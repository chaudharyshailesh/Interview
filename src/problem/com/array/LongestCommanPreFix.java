package problem.com.array;

public class LongestCommanPreFix {

	public static void main(String[] args) {
		
		String [] strs = {"flower","flow","flight"};
		String result = longestCommanPreFix(strs);
		System.out.println("Longest Commona Prefix :"+result);

	}

	private static String longestCommanPreFix(String[] strs) {
		int ln = strs[0].length();
		for(int i=0;i<strs.length;i++) {
			ln = Integer.min(ln, strs[i].length());
		}
		for(int i = 0; i<ln; i++) {
			char ch = strs[0].charAt(i);
			for(int j=1;j<strs.length;j++) {
				if(strs[j].charAt(i) !=ch) {
					return strs[j].substring(0, i);
				}
			}
		}
		return strs[0].substring(0, ln);
		
	}

}
