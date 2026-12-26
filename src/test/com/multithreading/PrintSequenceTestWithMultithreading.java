package test.com.multithreading;
import java.lang.Runnable;

public class PrintSequenceTestWithMultithreading {
	private static volatile Object mutex = new Object();
	private static volatile int value = 0;

	class Even implements Runnable {

		@Override
		public void run() {
			synchronized (mutex) {
				int i = 2;
				while (i <= 10) {
					if (value == 1) {
						System.out.println(i);
						i += 2;
						value = 0;
						mutex.notifyAll();
					} else {
						try {
							mutex.wait();
						} catch (InterruptedException e) {
							Thread.currentThread().interrupt();
						}
					}
				}
			}

		}

	}

	class Odd implements Runnable{

		@Override
		public void run() {
			synchronized (mutex) {
				int i = 1;
				while (i <= 10) {
					if (value == 0) {
						System.out.println(i);
						i += 2;
						value = 1;
						mutex.notifyAll();
					} else {
						try {
							mutex.wait();
						} catch (InterruptedException e) {
							Thread.currentThread().interrupt();
						}
					}
				}

			}
		}

	}

	public static void main(String[] args) {
		PrintSequenceTestWithMultithreading print = new PrintSequenceTestWithMultithreading();
		Thread t = new Thread(print.new Even(), " Even Thread ");
		Thread t1 = new Thread(print.new Odd(), " Odd Thread ");
		t.start();
		t1.start();

	}

}
