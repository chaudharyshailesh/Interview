package test.com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupingMapTest {

	public static void main(String[] args) {
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(12, "Suman", 27));
		list.add(new Employee(4, "Narendra", 24));
		list.add(new Employee(32, "Shailesh", 30));
		list.add(new Employee(45, "Pream Lata", 56));
		list.add(new Employee(6, "Samayra", 2));
		list.add(new Employee(76, "Aman", 29));
		list.add(new Employee(9, "Jack", 43));
		list.add(new Employee(7, "Mike", 40));
		list.add(new Employee(11, "Rashid", 40));
		list.add(new Employee(13, "Hemant", 43));
		list.add(new Employee(14, "Sitansu", 30));
		
		
		Map<Integer, List<Employee>> map=list.stream().collect(Collectors.groupingBy(Employee::getAge));
		for(Map.Entry<Integer, List<Employee>> m: map.entrySet()) {
			m.getValue().stream().forEach(a->System.out.println("Id : "+a.getId()+" name: "+a.getName()+" age: "+a.getAge()+" Group By Age: "+m.getKey()));
		}

//list.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.toList())).forEach((Integer key, List<Employee> value)->System.out.println(key+":"+value.forEach(a->System.out.print(a.name))));
		Map<Integer, String> listMap = list.stream().collect(Collectors.toMap(Employee::getId, Employee::getName));
		Map<Integer,String> m=new HashMap<>();
		m.put(1, "");
		m.put(2, "");
		m.put(4, "");
		m.put(5, "");
		System.out.println(listMap);
		Map<Employee,Long> map1=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(">>>>>>>>>>>>>>>>>>>");
		System.out.println(map1);
	}
	
	

}
