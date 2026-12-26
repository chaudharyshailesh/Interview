package problem.com.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergTwoArrayList {

	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,4,7,9);
		List<Integer> list2 = Arrays.asList(1,3,4,8,11,12);
		List<Integer> result = mergArrayList(list1,list2);
		result.forEach(a->System.out.println(a));

	}

	private static List<Integer> mergArrayList(List<Integer> list1, List<Integer> list2) {
		List<Integer> result = new ArrayList<>();
		int i = 0;
		int j = 0;
		while(list1.size()>i && list2.size()>j) {
			if(list1.get(i) <= list2.get(j)) {
				result.add(list1.get(i));
				i++;
			}else {
				result.add(list2.get(j));
				j++;
			}
		}
		if(list1.size()>i) {
			result.add(list1.get(i));
			i++;
		}
		if(list2.size()>j) {
			result.add(list2.get(j));
			j++;
		}
		return result;
	}

}
