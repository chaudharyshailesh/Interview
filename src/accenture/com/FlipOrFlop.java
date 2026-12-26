package accenture.com;

public class FlipOrFlop {
	
	/*
	 * Problem Statement: You are given an array of size input1 containing values
	 * (e.g., binary 0 and 1). You want to eliminate identical adjacent elements
	 * (i.e., ensure no two adjacent elements are the same: 0, 1, 0, 1... or 1, 0,
	 * 1, 0...). input3 indicates whether you are allowed to change the first
	 * element or represents the flip cost.
	 * 
	 */
	public static void main(String[] args) {
		int [] input2 = new int[2];
		input2[0]=5;
		input2[1]=7;
		
    System.out.println(flipOrFlopImpl(2,input2,5));
	}
	
	public static int flipOrFlopImpl(int input1, int [] input2, int input3) {
		
		int flipPatternA = 0;
		int flipPatternB = 0;
		
		for(int i = 0; i< input1; i++) {
		int expectedA = (i%2==0)? 0:1;
		int expectedB = (i%2==0)? 1:0;
		
		if(input2[i] != expectedA) {
			flipPatternA++;
		}
		
		if(input2[i]!= expectedB) {
			flipPatternB++;
		}
		}
		int minFlip = Math.min(flipPatternA, flipPatternB);
		return minFlip;
		
	}

}
