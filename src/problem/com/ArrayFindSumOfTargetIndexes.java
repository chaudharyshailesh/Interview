package problem.com;

import java.util.HashMap;
import java.util.Map;

public class ArrayFindSumOfTargetIndexes {

	public static void main(String[] args) {
		int arr[]={2,7,11,15};
		int target=9;
		int [] res=sumIndexes(arr,target);
		System.out.println(res[0]+", "+res[1]);
		
	}

	private static int [] sumIndexes(int[] arr, int target) {
		 Map<Integer, Integer> targetMap = new HashMap<Integer, Integer>();
	        for(int i=0; i<arr.length; i++){
	        	int num=target - arr[i];
	            if(targetMap.containsKey(num)){
	               
	                return new int[] {i,targetMap.get(num)};
	            }
	            targetMap.put(arr[i],i);
	        }
			return new int[] {-1,-1};
	}

}
