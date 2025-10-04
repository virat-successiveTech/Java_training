public class StringTemplates {
    public static void main(String[] args) {
        String name = "Alice";
        int age = 25;

        // ✅ Use STR."..." for string template, backslash needed
        String message = STR."My name is \{name} and I am \{age} years old.";

        System.out.println(message);
    }
}
