package problem.com;

import test.com.Employee;

public class ConstructorCopyTest {

	public static void main(String[] args) {
		Employee emp1=new Employee(2,"Shailesh",31);
		System.out.println(emp1);
		Employee emp2=new Employee(emp1);
		System.out.println(emp2);
		Employee emp3=emp1;
		System.out.println(emp3);
		emp2.setName("Rakesh");
		System.out.print(emp1);

	}

}
