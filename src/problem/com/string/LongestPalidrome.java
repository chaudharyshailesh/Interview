package problem.com.string;

public class LongestPalidrome {

	public static void main(String[] args) {

		String s = "cbbd";

		String max = longestPalidrome(s);
		System.out.println("longest Palidrome : " + max);

	}

	private static String longestPalidrome(String s) {
		int start = 0;
		int end = 0;
		char[] input = s.toCharArray();
		if (s == null || s.length() < 2) {
			return s;
		}
		for (int i = 1; i < input.length; i++) {
			int left_length = expandToAroundCentor(input, i, i);
			int right_length = expandToAroundCentor(input, i, i + 1);
			int maxln = Math.max(left_length, right_length);
			if (maxln > end - start) {
				start = i - (maxln - 1) / 2;
				end = i + maxln / 2;
			}
		}
		return s.substring(start, end + 1);
	}

	private static int expandToAroundCentor(char[] s, int left, int right) {
		while (left >= 0 && right < s.length && s[left] == s[right]) {
			right++;
			left--;
		}

		return right - left - 1;
	}

}
