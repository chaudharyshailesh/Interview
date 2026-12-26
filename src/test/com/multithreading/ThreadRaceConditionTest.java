package test.com.multithreading;
class Shared{
	private volatile int count;

	public int getIncrement() {
		return count;
	}

	public void increment() {
		count++;
	}
	/*
	 * public void increment() { synchronized(this) { count++; } }
	 */
	
	/*
	 * private AtomicInteger count = new AtomicInteger(0);
	 * 
	 * public int getIncrement() { return count.get(); }
	 * 
	 * public void increment() { count.incrementAndGet(); }
	 */
	
}
public class ThreadRaceConditionTest {

	public static void main(String[] args) throws InterruptedException {
		Shared shared = new Shared(); 
		
		Thread t1 = new Thread(()->{
			System.out.println("Thread 1 started ");
			for(int i=0;i<5000;i++) {
				shared.increment();
			}
			System.out.println("Thread 1 completed");
		});
		
		Thread t2 = new Thread(()->{
			System.out.println("Thread 2 started");
			for (int i = 0; i < 5000; i++) {
				shared.increment();
			}
			System.out.println("Thread 2 completed");
		});
		
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Total Thread1 and Thread2 : "+shared.getIncrement());
	}

}
