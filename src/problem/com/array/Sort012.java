package problem.com.array;

import java.util.Arrays;

public class Sort012 {

	public static void main(String[] args) {
		int[] arr = {0, 0, 0, 1, 1, 1, 2, 0, 1};
		int low = 0;   //where zero should go
		int mid = 0;  //current position
		int high = arr.length-1; // where two should go
		while(mid<=high) {
			if(arr[mid]==0) {
				int temp = arr[mid];
				arr[mid] = arr[low];
				arr[low] = temp;
				low++;
				mid++;
			}else if(arr[mid]==1) {
				mid++;
			}else {
				int temp = arr[mid];
				arr[mid] = arr[high];
				arr[high] = temp;
				high--;
			}
			
		}
		System.out.println(Arrays.toString(arr));
	}

}
