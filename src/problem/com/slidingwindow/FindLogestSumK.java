package problem.com.slidingwindow;

public class FindLogestSumK {

	public static void main(String[] args) {
		int [] arr = {2,5,-1,0,8};
		int k=3;
		System.out.println(maxSumArray(arr,k));

	}

	private static int maxSumArray(int[] arr, int k) {
		int n=arr.length;
		if(n<=k) {
			System.out.println("invalid");
			return -1;
		}
		int max_sum = 0;
		for(int i=0;i<k;i++) {
			max_sum +=arr[i];	
		}
		int window_sum = max_sum;
		for(int i=k;i<n;i++) {
			window_sum +=arr[i]-arr[i-k];
			max_sum = Math.max(max_sum, window_sum);
		}
		return max_sum;
	}

}
