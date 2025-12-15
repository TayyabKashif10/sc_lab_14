import java.util.concurrent.CopyOnWriteArrayList;

class ListWorker extends Thread {
    private final CopyOnWriteArrayList<String> list;
    private final int id;

    public ListWorker(CopyOnWriteArrayList<String> list, int id) {
        this.list = list;
        this.id = id;
    }

    @Override
    public void run() {
        // concurrent write
        list.add("Thread " + id);

        // concurrent read
        for (String value : list) {
            System.out.println("Thread " + id + " reads: " + value);
        }
    }
}

public class Task3 {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();

        Thread t1 = new ListWorker(sharedList, 1);
        Thread t2 = new ListWorker(sharedList, 2);
        Thread t3 = new ListWorker(sharedList, 3);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final list: " + sharedList);
    }
}
