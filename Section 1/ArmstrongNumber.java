import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        int originalNum = num;
        int sum = 0;
        int digits = String.valueOf(num).length(); // count number of digits

        while (num != 0) {
            int digit = num % 10;         // extract last digit
            sum += Math.pow(digit, digits); // raise to the power of digits and add
            num /= 10;                    // remove last digit
        }

        if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }

        sc.close();
    }
}
