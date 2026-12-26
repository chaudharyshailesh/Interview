package test.com;

public class SingleTonetest {
	
	private static SingleTonetest instance=null;
	public String name;
	public int age;
	private SingleTonetest() {
		name="Ram";
		age=20;
	}

	public static SingleTonetest getInstance() {
		if(instance==null) {
			synchronized(instance) {
				if(instance==null) {
					instance=new SingleTonetest();	
				}
			}
		}
		
		return instance;
		
	}
}
