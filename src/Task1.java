class NumberPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
            try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
            
        }
    }
}

class SquarePrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square: " + (i * i));
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            	e.printStackTrace();
            }
        }
    }
}

public class Task1 {
    public static void main(String[] args) {
        Thread numberPrintingThread = new Thread(new NumberPrinter());
        Thread squarePrintingThread = new Thread(new SquarePrinter());

        numberPrintingThread.start();
        squarePrintingThread.start();
    }
}
