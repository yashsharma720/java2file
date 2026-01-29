import java.util.Scanner;

public class diamondpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();


        for (int i = 0; i < n; i++) {
            // Print spaces for centering
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 0; j < i + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower part of diamond (inverted pyramid)
        for (int i = 0; i < n; i++) {
            // Print spaces for centering
            for (int j = 0; j < i+2; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 0; j < n - i-1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\nDiamond pattern completed!");
        sc.close();
    }
}

