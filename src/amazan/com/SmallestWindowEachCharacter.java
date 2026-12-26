package amazan.com;

import java.util.HashMap;
import java.util.Map;

class Solution {
	  public String minWindow(String searchString, String t) {

	    // Creating Map for storing the frequency
	    Map<Character, Integer> requiredCharacters = buildMappingOfCharactersToOccurrences(t);
	    Map<Character, Integer> windowCharacterMapping = new HashMap<Character, Integer>();

	    int left = 0;
	    int right = 0;

	    int totalCharFrequenciesToMatch = requiredCharacters.size();
	    int charFrequenciesInWindowThatMatch = 0;

	    // This will store the minimum length of valid substring
	    int minWindowLengthSeenSoFar = Integer.MAX_VALUE;

	    // It will store the actual substring
	    String minWindow = "";

	    // Here we calculate the ans using 2 pointer's approach
	    while (right < searchString.length()) {
	      char characterAtRightPointer = searchString.charAt(right);
	      addCharacterToHashtableMapping(windowCharacterMapping, characterAtRightPointer);

	      boolean rightCharIsARequirement = requiredCharacters.containsKey(characterAtRightPointer);
	      if (rightCharIsARequirement) {
	        boolean requirementForCharacterMet = requiredCharacters.get(characterAtRightPointer)
	            .intValue() == windowCharacterMapping.get(characterAtRightPointer).intValue();

	        if (requirementForCharacterMet) {
	          charFrequenciesInWindowThatMatch++;
	        }
	      }

	      while (charFrequenciesInWindowThatMatch == totalCharFrequenciesToMatch && left <= right) {
	        char characterAtLeftPointer = searchString.charAt(left);
	        int windowSize = right - left + 1;

	        if (windowSize < minWindowLengthSeenSoFar) {
	          minWindowLengthSeenSoFar = windowSize;
	          minWindow = searchString.substring(left, right + 1);
	        }

	        windowCharacterMapping.put(characterAtLeftPointer, windowCharacterMapping.get(characterAtLeftPointer) - 1);

	        boolean leftCharIsARequirement = requiredCharacters.containsKey(characterAtLeftPointer);
	        if (leftCharIsARequirement) {
	          boolean characterFailsRequirement = windowCharacterMapping.get(characterAtLeftPointer)
	              .intValue() < requiredCharacters.get(characterAtLeftPointer).intValue();

	          if (characterFailsRequirement) {
	            charFrequenciesInWindowThatMatch--;
	          }
	        }

	        left++;
	      }

	      right++;
	    }

	    return minWindow;
	  }

	  // Helper function for computing the character's frequency of a string
	  private Map<Character, Integer> buildMappingOfCharactersToOccurrences(String s) {
	    Map<Character, Integer> map = new HashMap<Character, Integer>();

	    for (int i = 0; i < s.length(); i++) {
	      int occurrencesOfCharacter = map.getOrDefault(s.charAt(i), 0);
	      map.put(s.charAt(i), occurrencesOfCharacter + 1);
	    }

	    return map;
	  }
	  
	  // Helper function to insert a character in the map
	  private void addCharacterToHashtableMapping(Map<Character, Integer> map, Character c) {
	    int occurrences = map.getOrDefault(c, 0);
	    map.put(c, occurrences + 1);
	  }
	}

public class SmallestWindowEachCharacter {

	public static void main(String[] args) {
		String s="donutsandwafflemakemehungry";
		String target="flea";
		//Optimal solution
		System.out.println("****Optimal solution*****");
		Solution solution=new Solution();
		String res=solution.minWindow(s,target);
		System.out.println(res);
		//Brute Force solution
		System.out.println("#####Brute Force solution####");
        String result=minWindow(s,target);
        System.out.println(result);
	}

	 public static String minWindow(String searchString, String t) {
		    int n = searchString.length();

		    // It contains the min length seen so far
		    int minWindowLengthSeenSoFar = Integer.MAX_VALUE;

		    // It contains the minimum length substring
		    String minWindow = "";

		    // The nested for loop help us generate all the substrings
		    for (int left = 0; left < n; left++) {
		      for (int right = left; right < n; right++) {

		        // Generate the substring
		        String windowSnippet = searchString.substring(left, right + 1);

		        // Check if the generated char contains all the characters of target
		        boolean windowContainsAllChars = stringContainsAllCharacters(windowSnippet, t);

		        // If it is a valid substring
		        // And the length is less than the minimum so far
		        // Update the answer
		        if (windowContainsAllChars && windowSnippet.length() < minWindowLengthSeenSoFar) {
		          minWindowLengthSeenSoFar = windowSnippet.length();
		          minWindow = windowSnippet;
		        }
		      }
		    }

		    return minWindow;
		  }

		  // Helper function to check if all the char of string are
		  // Present in the string searchString
		  private static boolean stringContainsAllCharacters(String searchString, String t) {

		    // Hash Map for storing the character frequency
		    Map<Character, Integer> requiredCharacters = new HashMap<Character, Integer>();

		    // Store the frequency of all the characters of string t
		    for (int i = 0; i < t.length(); i++) {
		      int occurrencesOfCharacter = requiredCharacters.getOrDefault(t.charAt(i), 0);

		      requiredCharacters.put(t.charAt(i), occurrencesOfCharacter + 1);
		    }

		    // Traverse the searchString
		    for (int i = 0; i < searchString.length(); i++) {
		      char curChar = searchString.charAt(i);

		      if (requiredCharacters.containsKey(curChar)) {
		        // Calculate what the new occurrence count will be
		        int newOccurrenceCount = requiredCharacters.get(curChar) - 1;

		        /*
		         * If we have satisfied all of the characters for this character, remove the key
		         * from the hashtable.
		         * 
		         * Otherwise, just update the mapping with 1 less occurrence to satisfy for
		         */
		        if (newOccurrenceCount == 0) {
		          requiredCharacters.remove(curChar);
		        } else {
		          requiredCharacters.put(curChar, newOccurrenceCount);
		        }
		      }
		    }

		    /*
		     * If we satisfied all characters the the required characters hashtable will be
		     * empty
		     */
		    return requiredCharacters.isEmpty();
		  }
		}