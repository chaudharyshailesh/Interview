package java8problem.com.map;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

	public static void main(String[] args) {
		int [] arr = {2,2,1,1,1,2,2};
		int result = majorityElement(arr);
		System.out.println(result);

	}
      public static int majorityElement(int[] nums) {
        
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        Map.Entry<Integer, Integer> majorityValue =  map.entrySet().stream().max((a, b)->a.getValue().compareTo(b.getValue())).get();
           
    
		return majorityValue.getKey();

    }

}
