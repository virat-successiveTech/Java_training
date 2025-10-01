record Person(String name, int age) {
    
    String greet() {
        return "Hello, my name is " + name + " and I am " + age + " years old.";
    }
}

public class PersonRecordExample {
    public static void main(String[] args) {
        
        Person p1 = new Person("Virat", 25);

        
        System.out.println("Name: " + p1.name());
        System.out.println("Age: " + p1.age());

        
        System.out.println(p1.greet());

        
        Person p2 = new Person("Virat", 25);
        System.out.println("p1 equals p2? " + p1.equals(p2));
        System.out.println("p1: " + p1); 
    }
}
