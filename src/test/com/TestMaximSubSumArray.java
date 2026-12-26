package test.com;

public class TestMaximSubSumArray {

	public static void main(String[] args) {
		int []array= {-2,2,5,-11,6};
		int max=maxsumarry(array);
		System.out.println("maximum sub sum array "+max);
	}

	private static int maxsumarry(int[] array) {
		int max_num=array[0];
		int currt_num=max_num;
		for(int i=1;i<array.length;i++){
			currt_num=Math.max(currt_num+array[i], array[i]);
			max_num=Math.max(currt_num, max_num);
		}
		return max_num;	
		}

}
