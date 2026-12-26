package problem.com;

public class SumOfNumberEvenPositionOddAndOddPostitionEven {

	public static void main(String[] args) {
		int n = 457892;
        getSum(n);

	}
	
	public static void getSum(int n) {
		n=reverse(n);
		int evenSum=0,oddSum=0,c=1;
		while(n!=0) {
			if(c%2==0) {
			evenSum+=n%10;	
				
			}else {
				oddSum+=n%10;
			}
				n/=10;
				c++;
			
		}
		System.out.println("even number "+evenSum);
		System.out.println("odd number "+oddSum);
	
	}

	private static int reverse(int n) {
		int rev=0;
		while(n!=0) {
			rev=(rev*10)+(n%10);
			n/=10;
		}
		return rev;
	} 

}
