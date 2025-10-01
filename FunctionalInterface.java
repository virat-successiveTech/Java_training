import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterface {
    public static void main(String[] args) {
        
Predicate<Integer> isEven = n -> n % 2 == 0;
System.out.println(isEven.test(4)); // true


Consumer<String> printer = s -> System.out.println(s.toUpperCase());
printer.accept("hello"); // HELLO


Supplier<Double> randomSupplier = () -> Math.random();
System.out.println(randomSupplier.get()); // random number


Function<String, Integer> lengthFunc = s -> s.length();
System.out.println(lengthFunc.apply("Java")); // 4

    }
}
