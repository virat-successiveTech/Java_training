import java.util.Scanner;


class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}
public class MultipleCatchFixed {
    static void processNumber(int num) throws NegativeNumberException {
        if (num < 0) {
            throw new NegativeNumberException("Negative numbers are not allowed!");
        }

        int result = 100 / num; 
        System.out.println("100 / " + num + " = " + result);

        int[] arr = new int[5];
        arr[num] = 50; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            processNumber(num); 

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: " + e.getMessage());
        } catch (NegativeNumberException e) { 
            System.out.println("Custom exception caught: " + e.getMessage());
        } catch (Exception e) { 
            System.out.println("Some other exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
