import java.util.Scanner;

public class RightAngledTriangle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {  // loop for rows
            for (int j = 1; j <= i; j++) {  // loop for stars in each row
                System.out.print("*");
            }
            System.out.println(); // move to next row
        }

        sc.close();
    }
}
