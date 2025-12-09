package session2;

public class Exeption_Handling {
    

    // Method to perform integer division
    public static void divide(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }
    }

    public static void main(String[] args) {
        divide(10, 2);  // Valid division
        divide(10, 0);  // Causes ArithmeticException
    }
}
