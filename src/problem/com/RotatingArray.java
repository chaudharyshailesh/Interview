package problem.com;

public class RotatingArray {

	public static void main(String[] args) {
		/*Print the array cyclically in a loop.
		Array-[1,2,3,4,5,6]
		NumbersPerOutputLine- 5
		OutputLines – 3

		Output :
		1 2 3 4 5 //Line 1
		6 1 2 3 4 // Line 2
		5 6 1 2 3 // Line 3

		Array-[1,2,3,4,5,6]
		NumbersPerOutputLine- 4
		OutputLines – 4

		Output :
		1 2 3 4 //Line 1
		5 6 1 2 // Line 2
		3 4 5 6 // Line 3
		1 2 3 4 //Line 4 */
		
		
		int [] arr= {1,2,3,4,5,6};
		int numbersPerOutputLine=5;
		int outputLines = 3;
		printCyclicArray(arr,numbersPerOutputLine,outputLines);
	}

	private static void printCyclicArray(int[] arr, int numbersPerOutputLine, int outputLines) {
		for(int i=0;i<outputLines;i++) {
			
			for(int j=0;j<numbersPerOutputLine;j++) {
				System.out.print(arr[j] +" ");
			}
			rotate(arr);
			
			System.out.println();
		}
	}

	private static void rotate(int[] arr) {
		int i=0,j=arr.length-1;
		while(i!=j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
			i++;
		}
		
	}

}
