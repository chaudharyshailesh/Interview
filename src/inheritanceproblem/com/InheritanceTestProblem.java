package inheritanceproblem.com;

import java.sql.SQLException;

public class InheritanceTestProblem {

	public static void main(String[] args){
		System.out.println("start ........");
		ParentTest p=new ChildTest();
		System.out.println("end >>>>>>>>>>>");
		
		Parents pt=new Childs();
		try {
			pt.add();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("<><><><><>><><><><><><>");
		Parents parent=new Parents();
		parent.add(10, 10.0);
	}

}
