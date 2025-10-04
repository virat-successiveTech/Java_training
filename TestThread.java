class MyThread extends Thread {
    public void run() {
        try {
            Thread.sleep(1000); // Simulate some work with a sleep
                   System.out.println("Thread running: " + Thread.currentThread().getName());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
class secondThread extends Thread {
    public void run() {
        System.out.println("Thread running: " + Thread.currentThread().getName());
    }
}

public class TestThread {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start(); 
        // starts new thread
        secondThread t2 = new secondThread();
        t2.start();
    }
}
