package problem.com;

class A6 {
	public void get() {

		System.out.println("Hello");

	}

	public A6(String name) {
		System.out.println("Parrent A6 : "+name);
	}

}

class B6 extends A6 {

	public B6(String name) {
		super(name);
		System.out.println("Child B6");
		
	}

	public void get() throws ArithmeticException {

		System.out.println("Hi");

	}
	/*
	 * public B6(String name) { System.out.println("Child B6"); }
	 */

}

public class ProblemTest{
	public ProblemTest() {
		System.out.println("super Child ProblemTest");
	}
	public static void main(String[] args) {
		A6 a=new B6("SKC");
		a.get();
	}
}