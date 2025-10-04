
import java.util.concurrent.*;

public class TestCompletableFuture {
    public static void main(String[] args) throws Exception {
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 5)
            .thenApply(n -> n * n)
            .thenApply(n -> n + 10);

        System.out.println(future.get()); // 35
    }
}
