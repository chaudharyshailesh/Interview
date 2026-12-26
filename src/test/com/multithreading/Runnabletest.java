package test.com.multithreading;

@FunctionalInterface
interface Runnable {
	public abstract void run();
}
class RunnableImplemention implements Runnable{

	@Override
	public void run() {
		System.out.println("Thread user definded : "+Thread.currentThread().getName());
		
	}
	
}
public class Runnabletest {

	public static void main(String[] args) {
		new Thread(new RunnableImplemention()::run).start();
		new Thread(()->System.out.println("Thread user definded lameda expression : "+Thread.currentThread().getName())).start();

	}

}
