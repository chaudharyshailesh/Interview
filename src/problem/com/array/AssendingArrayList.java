package problem.com.array;

import java.util.Arrays;

public class AssendingArrayList {

	public static void main(String[] args) {
		 int [] arr = {4,5,7,8,9,10,14,11,2,6,3};
		 int ln = arr.length;
		 int start = 0;
		 int end = ln-1;
		 System.out.print(Arrays.toString(arr));
		 System.out.println();
		 System.out.println("**************************************");
		 mergesort(arr,start,end);
		 
		System.out.print(Arrays.toString(arr));
		

	}

	private static void mergesort(int[] arr, int start, int end) {
		 
		    if(start>=end) {
		    	return;
		    }
			int mid = start + (end - start)/ 2;
			//System.out.println("mid  :" + mid);
            
			//divide 
			mergesort(arr,start,mid);
			mergesort(arr, mid+1,end);
			
			//merge
			merge(arr,start, mid, end);
		

	}

	private static void merge(int[] arr, int start, int mid, int end) {
		int n1 = mid-start+1;
		int n2 = end - mid;
		int [] arr1 = new int [n1];
		int [] arr2 = new int [n2];
		for(int i=0;i<n1;i++) {
			arr1[i] = arr[start+i];
			}
		for(int i=0;i<n2	;i++) {
			arr2[i] = arr[mid+1+i];
			}
		int i = 0;//left
		int j = 0;//right
		int k = start;
		while(i<n1 && j<n2) {
			if(arr1[i]<arr2[j]) {
				arr[k] = arr1[i];
				i++;
			}else {
				arr[k] = arr2[j];
				j++;
			}
			k++;
		}
		while(i<n1) {
			arr[k] = arr1[i];
			i++;
			k++;
		}
		while(j<n2) {
			arr[k] = arr2[j];
			j++;
			k++;
		}
	}

}
