/**
 * Problem: Armstrong Number
 * Difficulty: Easy
 * Topic: Mathematics
 * Approach: Digit Extraction
 * Time Complexity: O(d)
 * Space Complexity: O(1)
 *
 * d = Number of digits
 */

import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int sum = 0;
        int temp = n;

        while (temp != 0) {
            int rem = temp % 10;
            sum = sum + (rem * rem * rem);
            temp = temp / 10;
        }

        if (n == sum) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }

        scan.close();
    }
}