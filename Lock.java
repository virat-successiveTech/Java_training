import java.util.concurrent.locks.ReentrantLock;

class CounterLock {
public static void main(String[] args) {
  
    private int count = 0;
    private ReentrantLock lock = new ReentrantLock();

    void increment() {
        lock.lock();
        try { count++; }
        finally { lock.unlock(); }
    }

    int getCount() { return count; 
}
}


