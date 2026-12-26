package problem.com;

public class CycleShifting {
	
	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5,6};
		int numbersPerOutputLine=5;
		int outputLines = 3;
		moveLeft(arr,outputLines);
		
	}
	public static void moveLeft(int[] arr, int num) {
	    int[] temp = new int[num];

	    for (int i = 0; i < num; i++) {
	        temp[i] = arr[i];
	    }

	    for(int i = arr.length - num; i > 0; i++) {
	        arr[i-num] = arr[i];
	    }

	    for (int i = 0; i < num; i++) {
	        arr[i] = temp[i];
	    }
	    for(int i=0;i<arr.length;i++) {
	    	System.out.print(i+" ");
	    }
	}
}
