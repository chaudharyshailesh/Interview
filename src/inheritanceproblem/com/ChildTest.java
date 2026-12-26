package inheritanceproblem.com;
class ParentTest{
	static{
		System.out.println("ParentTest static block");
	}
	
	ParentTest(){
		System.out.println("ParentTest empty constructor");
	}
}
public class ChildTest extends ParentTest{
	
	static{
		System.out.println("ChildTest static block");
	}
	ChildTest(){
		System.out.println("ChildTest empty constructor");
	}

}
