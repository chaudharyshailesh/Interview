package problem.com;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FailSafeIterator {


	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap<>();
		map.put(200, "Success");
		map.put(404, "Not Found");
		map.put(500, "Internal Server error");
		map.put(400, "Bad Request");
		map.put(401, "Authorization error");
		map.put(103, "Forbidden");
		map.put(201, "Created");
		map.put(204, "No Content");
		map.put(405, "Method Not Allowed");
		
		//concurrent modification exception getting
		System.out.println("map Size : "+map.size());
		Iterator<?> itr1=map.keySet().iterator();
		while(itr1.hasNext()) {
			System.out.println(map.get(itr1.next()));
			map.put(408, "Request Timeout");
		}
		System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<");
		//concurrent modification exception resolved
		/*
		 * ConcurrentHashMap<Integer,String> cunMap=new ConcurrentHashMap<>(map);
		 * System.out.println("concurrent map Size : "+cunMap.size()); Iterator<?>
		 * itr=cunMap.keySet().iterator(); while(itr.hasNext()) {
		 * System.out.println(cunMap.get(itr.next())); cunMap.put(408,
		 * "Request Timeout"); }
		 */
	}

}
