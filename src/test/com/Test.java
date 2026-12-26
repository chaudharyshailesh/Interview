package test.com;

public class Test<T> {
	private T t;
	public T get() {
		return t;
	}
	public void set(T t) {
		this.t=t;
	}

	public static void main(String[] args) { 
		Test t=new Test();
		t.set("demo");
		t.set(10);
		t.set("%");
		System.out.println(t.get());
	
	}

}
