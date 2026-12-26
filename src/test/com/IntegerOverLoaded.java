package test.com;

public class IntegerOverLoaded {

	public int sum(int a,int b) {
		System.out.println("int value");
		return a+b;
	};
	public Integer sum(Integer a,Integer b) {
		System.out.println("Integer value");
		return a+b;
	};
}
