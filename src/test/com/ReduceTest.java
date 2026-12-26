package test.com;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class ReduceTest {

	public static void main(String[] args) {
		 // creating a list of Strings
        List<String> words = Arrays.asList("GFG", "Geeks", "for",
                                           "GeeksQuiz", "GeeksforGeeks");
        Optional<String> longestString=words.stream().reduce((w1,w2)->w1.length()>w1.length()?w1:w2);
        System.out.println("The longestString is : " + longestString.get());
        int product = IntStream.range(2,6)
                .reduce((num1, num2) -> num1 * num2)
                .orElse(-1);

   // Displaying the product
   System.out.println("The product is : " + product);
	}

}
