import java.util.*;
public class LamdaExpressions {
    public static void main (String args[])
    {
    
        Runnable r = () -> System.out.println("Hello, World!");
        r.run();
        r.run();
        r.run();
        List<String> list = List.of("Apple", "Banana", "Cherry");
        list.forEach(item -> System.out.println(item));

    }
}
