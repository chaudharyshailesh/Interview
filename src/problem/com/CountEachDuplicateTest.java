package problem.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ForkJoinPool;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountEachDuplicateTest {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>(Arrays.asList(2,3,4,5,6,7,4,6,2,5,8,9,3,5,5,6,4,4));
		Map<Integer, Long> map=list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(map);
		System.out.println("How Many Core In  my CPU : "+ForkJoinPool.commonPool().getParallelism());
	}

}
