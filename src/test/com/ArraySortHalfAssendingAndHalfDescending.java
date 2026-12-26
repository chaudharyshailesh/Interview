package test.com;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ArraySortHalfAssendingAndHalfDescending {

	public static void main(String[] args) {
		int [] arr= {3,4,1,9,5,6,2,7,18,8};
		System.out.println("simple for loop using ");
		for(int i=0;i<arr.length/2;i++) {
			for(int j=i+1;j<arr.length/2+1;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		for(int i=arr.length/2;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		for(Integer i:arr) {
		System.out.print(i+", ");
		}
		System.out.println();
		List<Integer> list=Arrays.asList(3,4,1,9,5,6,2,7,18,8);
		Comparator<Integer> cop=new Comparator<Integer>() {
			public int compare(Integer i,Integer j) {
				if(i>j) {
					return 1;
				}else if(i<j) {
					return -1;
				}
				return 0;
			}
		};
		Comparator<Integer> cdo=new Comparator<Integer>() {
			public int compare(Integer i,Integer j) {
				if(i>j) {
					return -1;
				}else if(i<j) {
					return 1;
				}
				return 0;
			}
		};
		List<Integer> first=list.subList(0, list.size()/2+1);
		List<Integer> last=list.subList(list.size()/2, list.size());
		Collections.sort(first, cop);
		Collections.sort(last, cdo);
		System.out.println("<<<<<<<<<<<<By Using Collection<<<<<<<<<<<<<<<<<");
		for(Integer i:list) {
			
			System.out.print(i +", ");
		}
		
	}

	

}
