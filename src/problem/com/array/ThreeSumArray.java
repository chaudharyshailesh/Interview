package problem.com.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ThreeSumArray {

	public static void main(String[] args) {
		int [] arr = {-1,0,1,2,-1,-4};
		List<List<Integer>> nums = threeSum(arr);
		System.out.println(nums);
		
	}
/**
	private static List<List<Integer>> threeSum(int[] arr) {
		List<List<Integer>> list = new ArrayList<>();
		int ln = arr.length;
		for (int i = 0; i < ln; i++) {
			for (int j = 0; j < ln; j++) {
				for (int k = 0; k < ln; k++) {
					if (i != j && i != k && k != j) {
						if (arr[i] + arr[j] + arr[k] == 0) {
							List<Integer> num = Arrays.asList(arr[i], arr[j], arr[k]);
							Collections.sort(num);
							if (!list.contains(num)) {
								list.add(num);
							}
						}
					}
				}
			}
		}
		return list;
	}
**/

private static List<List<Integer>> threeSum(int[] arr) {
	List<List<Integer>> result = new ArrayList<>();
	Arrays.sort(arr);
	int ln = arr.length;

	for (int i = 0; i < ln - 2; i++) {
		if (i > 0 && arr[i] == arr[i - 1]) {
			continue;
		}
		if (arr[i] > 0) {
			break;
		}
		int left = i + 1;
		int right = ln - 1;

		while (left < right) {
			int sum = arr[i] + arr[left] + arr[right];
			if (sum == 0) {
				result.add(Arrays.asList(arr[i], arr[left], arr[right]));
				left++;
				right--;
				if (left < right && arr[left] == arr[left - 1]) {
					left++;
				}
				if (left < right && arr[right] == arr[right + 1]) {
					right--;
				}
			}else if (sum<0) {
				left++;
			}else {
				right--;
			}
		}
	}
	return result;
}
	
}
