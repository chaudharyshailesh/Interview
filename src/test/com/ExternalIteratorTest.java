package test.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ExternalIteratorTest {
	public static void main(String[] args) {

		List<String> words = new ArrayList<>(Arrays.asList("pen", "pencil", "sky", "blue", "sky", "dog"));

		// external iterator
		// Concurrent modification exception

		/*
		 * for (String word: words) {
		 * 
		 * if ("sky".equals(word)) {
		 * 
		 * words.remove(word); } }
		 * 
		 * System.out.println(words);
		 */

		// Not getting Concurrent modification exception

		Iterator<String> iter = words.iterator();

		while (iter.hasNext()) {
			String s = iter.next();

			if ("sky".equals(s)) {
				iter.remove();
			}
		}

		System.out.println(words);

		/*
		 * words.removeIf(a->"sky".equals(a)); System.out.println(words);
		 */
	}
}
