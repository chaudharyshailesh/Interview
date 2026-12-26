package test.com.multithreading;
class A{
	
	public synchronized void d1(B b) {
		
	System.out.println("Thread1 class A method d1 aquare lock B ");
	try {
		Thread.sleep(500);
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
		System.out.println("Thread1 try to execute B's last() method ");
		b.last();
	}

	public synchronized void last() {
		System.out.println("Inside A's last method ");
		
	}
	
}
class B{
	
public synchronized void d2(A a) {
	System.out.println("Thread2 class B method d2 aquare lock A ");
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Thread2 try to execute A's last() method ");
		a.last();
	}

public synchronized void last() {
	
	System.out.println("Inside B's last method ");
}
	
}

public class DeadLock extends Thread {
	A a = new A();
	B b = new B();
	public void m1() {
		this.start();
		a.d1(b);
	}
	@Override
	public void run() {
		b.d2(a);
	}

	public static void main(String[] args) {
		DeadLock d = new DeadLock();
		d.m1();

	}

}
