import java.util.Scanner;

public class SwitchWithReturnExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day number as an integer:");
        int day = sc.nextInt();

        String type = switch(day) {
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> "Invalid";
        };

        System.out.println("The day entered is: " + type);
    }
}
