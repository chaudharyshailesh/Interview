package walmart.com;

import java.util.Arrays;
import java.util.Stack;

public class WarmarDayTest {
	/*Given an array of integers `temperatures` representing the daily temperatures, return an array `answer` such that `answer[i]` is the number of days you have to wait after the `i`-th day to get a warmer temperature. If there is no future day for which this is possible, keep `answer[i] == 0` instead.
	 
	Examples:
	 
	Input: `temperatures = [73,74,75,71,69,72,76,73]`  
	Output: `[1,1,4,2,1,1,0,0]`
*/
	public static void main(String[] args) {

		int[] arr = { 73, 74, 75, 71, 69, 72, 76, 73 };

		/*
		 * int[] result = new int[arr.length]; int temp = arr[arr.length-1]; for (int i
		 * = 0; i < arr.length; i++) { int nextdaywarm = 0; for (int j = i+1; j <
		 * arr.length-1; j++) { if (arr[i] < arr[j]) { nextdaywarm++; break; }
		 * nextdaywarm++;
		 * 
		 * } result[i] = nextdaywarm;
		 * 
		 * if (arr[arr.length - 2] < temp) { result[arr.length - 2] = 1; }
		 * 
		 * } for (int a : result) { System.out.println(a); }
		 */
		System.out.println(Arrays.toString(dailyTemprature(arr)));
		System.out.println("*************************************");
		System.out.println(Arrays.toString(dailyTempratureArray(arr)));
		 

	}
	public static int[] dailyTemprature(int [] temprature) {
		int n = temprature.length;
		int [] ans = new int [n];
		Stack<Integer> stack = new Stack<>(); //index store
		for(int i=0; i<n;i++) {
			while(!stack.isEmpty() && temprature[i]>temprature[stack.peek()]) {
				int prevIndex = stack.pop();
				ans[prevIndex] = i-prevIndex;
			}
			
			stack.push(i);
		}
		
		return ans;
		
	}
	
	public static int[] dailyTempratureArray(int [] temprature) {
		
		int n = temprature.length;
		int [] ans = new int [n];
		int [] stack = new int[n];
		int top = -1; //pointer
		for(int i=0; i<n; i++) {
			while(top >=0 && temprature[i]>temprature[stack[top]]) {
				int prevIndex = stack[top--];
				ans[prevIndex] = i-prevIndex;
			}
			stack[++top]=i;
		}
		
		return ans;
		
	}
}
