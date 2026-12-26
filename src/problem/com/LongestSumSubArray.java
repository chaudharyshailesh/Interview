 package problem.com;

public class LongestSumSubArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5,6,7,8,9,10};
		int sum=15;
		int [] result = findLongestSubSumArray(sum,arr);
		System.out.println(result[0]+" : "+result[result.length-1]);
	}

	private static int[] findLongestSubSumArray(int s, int[] arr) {
		int [] res=new int[] {-1};
		int sum=0;
		int left=0;
		int right=0;
		while(right<arr.length) {
			sum+=arr[right];
			while(left<right && sum>s) {
				sum-=arr[left++];
			}
			if(sum==s &&(res.length==1 || arr[1]-arr[0]<right-left)) {
				res=new int[] {left+1,right+1};
			}
			right++;
		}
				
		return res;
	}

}
