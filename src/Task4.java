import java.util.Random;

class BankAccount {
    private int balance = 0;

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount + ", balance: " + balance);
    }

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ", balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " tried to withdraw " + amount + ", insufficient funds. Balance: " + balance);
        }
    }

    public int getBalance() {
        return balance;
    }
}

class Client extends Thread {
    private final BankAccount account;
    private final Random random = new Random();

    public Client(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    @Override
    public void run() {
    	
    	// 5 random transactions each
        for (int i = 0; i < 5; i++) { // each client performs 5 transactions
            int amount = random.nextInt(100) + 1;
            if (random.nextBoolean()) {
                account.deposit(amount);
            } else {
                account.withdraw(amount);
            }

            // small delay
            try {
                Thread.sleep(random.nextInt(10));
            } catch (InterruptedException e) {
                // ignore
            }
        }
    }
}

public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread client1 = new Client(account, "Client 1");
        Thread client2 = new Client(account, "Client 2");
        Thread client3 = new Client(account, "Client 3");

        client1.start();
        client2.start();
        client3.start();

        client1.join();
        client2.join();
        client3.join();

        System.out.println("Final balance: " + account.getBalance());
    }
}
