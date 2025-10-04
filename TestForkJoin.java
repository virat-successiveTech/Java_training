import java.util.concurrent.*;

class SumTask extends RecursiveTask<Integer> {
    int[] arr; int start, end;
    SumTask(int[] arr, int start, int end) { this.arr = arr; this.start = start; this.end = end; }

    protected Integer compute() {
        if (end - start <= 2) { // small task
            int sum = 0;
            for (int i = start; i < end; i++) sum += arr[i];
            return sum;
        } else {
            int mid = (start + end) / 2;
            SumTask t1 = new SumTask(arr, start, mid);
            SumTask t2 = new SumTask(arr, mid, end);
            t1.fork();
            return t2.compute() + t1.join();
        }
    }
}

public class TestForkJoin {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        int[] arr = {1,2,3,4,5};
        SumTask task = new SumTask(arr, 0, arr.length);
        System.out.println(pool.invoke(task)); // 15
    }
}
