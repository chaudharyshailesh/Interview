package problem.com.dsa;

import java.util.PriorityQueue;

public class KthLargestElement {

	public static void main(String[] args) {
		int[] arr = {3, 2, 1, 5, 6, 4};
		int k = 3;
		int result = largestKthElement(arr,k);
		System.out.println(k+"th largest element : "+result);
	}

	private static int largestKthElement(int[] arr, int k) {
	
		PriorityQueue<Integer> q = new PriorityQueue<>();
		for(int i : arr) {
			q.offer(i);
			
			if(q.size()>k) {
				q.poll();
			}
		}
		return q.peek();
	}

}
