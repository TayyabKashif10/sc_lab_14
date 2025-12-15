class Counter {
    private int count = 0;

    // synchronized method to ensure thread safety
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class CounterThread extends Thread {
    
	// shared variable across threads
	private final Counter counter;

    public CounterThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
    }
}

public class Task2 {
    public static void main(String[] args) {
        Counter counter = new Counter();

        Thread t1 = new CounterThread(counter);
        Thread t2 = new CounterThread(counter);
        Thread t3 = new CounterThread(counter);

        t1.start();
        t2.start();
        t3.start();

        // collect threads
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
        	e.printStackTrace();
        }

        System.out.println("Final counter value: " + counter.getCount());
    }
}
