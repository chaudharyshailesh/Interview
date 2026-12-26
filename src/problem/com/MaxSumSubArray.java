package problem.com;

public class MaxSumSubArray {

	public static void main(String[] args) {
		int [] arr= {-2,2,7,8,0,0,-19,9,4};
		int result=continuionMaximumSumSubArray(arr);
		System.out.println(result);

	}

	private static int continuionMaximumSumSubArray(int[] arr) {
		int max_sum=arr[0];
		int current_sum=max_sum;

		for(int i=1;i<arr.length;i++) {
			current_sum=Math.max(arr[i]+current_sum, arr[i]);
			max_sum=Math.max(current_sum,max_sum);
		}
		return max_sum;
	}

}
