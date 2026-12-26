package test.com;

import java.util.PriorityQueue;

public class PriorityQueueTest {

	public static void main(String[] args) {
		int [] arr= {22,12,4,55,60,34,87,5};
		int k=3;
		PriorityQueue<Integer> pq=new PriorityQueue<>();
		for(int i=0;i<arr.length;i++) {
			if(i<k) {
			pq.add(arr[i]);
			}else {
				if(arr[i]>pq.peek()) {
					pq.remove();
					pq.add(arr[i]);
				}
			}
		}
		while(pq.size()>0) {
			System.out.println(pq.remove());
		}
		
		

	}

}
