package test.com;

import java.util.HashMap;
import java.util.Map;

public class HashEqualTest {

	public static void main(String[] args) {
		Map<Employee,Integer> map=new HashMap<>();
		map.put(new Employee(), 1);
		map.put(new Employee(), 10);
		map.put(new Employee(), 6);
		map.put(new Employee(), 9);
		map.put(new Employee(), 9);
		System.out.println("map size : "+map.size());

	}

}
