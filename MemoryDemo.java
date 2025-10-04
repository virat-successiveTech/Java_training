public class MemoryDemo {
    int num = 10; // stored in Heap (object field)
    public static void main(String[] args) {
        int x = 5; // stored in Stack
        MemoryDemo obj = new MemoryDemo(); // object in Heap
    }
}
