package problem.com;

public class FindReccuresionOfSumArray {

	public static void main(String[] args) {
		int [] arr= {3,4,8,5};
		int sum=sumOfArray(arr,arr.length);
		System.out.println(sum);
	}
	
	private static int sumOfArray(int [] arr,int n) {
		if(n<=0) {
			return 0;
		}
		return sumOfArray(arr,n-1)+arr[n-1];
		
	};

}
