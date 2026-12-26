package problem.com;

import java.sql.SQLException;

import test.com.MainMethodOberloded;

public class ExceptionTest {
	
	public static int getName() {
		try {
			int a=10/0;
			System.out.println("try block");
		return 1;
		}catch(Exception ex) {
			
			System.out.println("Exception block");
			return 2;
		}finally {

			System.out.println("finally block");
			
			return 3;
		}
	
		
	}
public static void main(String[] args) {
	int result=ExceptionTest.getName();
	System.out.println(result);
}
}
