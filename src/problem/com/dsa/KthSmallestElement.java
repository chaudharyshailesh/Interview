package problem.com.dsa;

import java.util.Comparator;
import java.util.PriorityQueue;

public class KthSmallestElement {

	public static void main(String[] args) {
		int[] arr = {3, 2, 1, 5, 6, 4};
		int k = 3;
		int result = smallestKthElement(arr,k);
		System.out.println(k+"th smalest element : "+result);

	}

	private static int smallestKthElement(int[] arr, int k) {
		Comparator<Integer> comp = (a,b)->b-a;
		PriorityQueue<Integer> pq = new PriorityQueue<>(comp);
		for(int a : arr) {
			pq.offer(a);
			if(pq.size()>k) {
				pq.poll();
			}
		}
		return pq.peek();
	}

}
