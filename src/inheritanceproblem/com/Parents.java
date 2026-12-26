package inheritanceproblem.com;

import java.sql.SQLException;

public class Parents {
	public void add(long a,double b) throws RuntimeException {
		System.out.println("Parents: add(long a,double b)");
	}
	public void add(double a,long b) throws RuntimeException {
		System.out.println("Parents: add(double a,long b)");
	}
	public void add() throws Exception {
		try {
		System.out.println("Parents");
		}catch(Exception e) {}
	}
}
class Childs extends Parents{
	public void add() throws SQLException{
		System.out.println("Childs");
	}
	
}