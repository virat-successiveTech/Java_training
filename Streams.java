import java.util.List;
import java.util.stream.Collectors;

class Streams
{
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");

names.stream()
     .filter(n -> n.startsWith("A"))
     .map(String::toUpperCase)
     .forEach(System.out::println); 

int sum = List.of(1,2,3,4,5)
            .stream()
            .reduce(0, (a,b) -> a + b);
System.out.println(sum); 

List<String> filtered = names.stream()
                             .filter(n -> n.length() > 3)
                             .collect(Collectors.toList());
System.out.println(filtered); 


//Parallel Streams 

List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);

int sum2 = numbers.parallelStream()
                 .filter(n -> n % 2 == 0)
                 .mapToInt(Integer::intValue)
                 .sum();
System.out.println(sum2); // 30

    }
}