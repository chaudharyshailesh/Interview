package test.com;

public class IntegerReverseTest {

	public static void main(String[] args) {
		int a = 876054321;
		long rev=0;
		while(0<a) {
			rev=rev*10+a%10;
			a/=10;
			if(Integer.MAX_VALUE <a || Integer.MIN_VALUE>a) {
				return;
			}
		}
		System.out.println(rev);
	}

}
