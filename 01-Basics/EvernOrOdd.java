/*
 * Problem: Check whether a number is Even or Odd
 * Difficulty: Easy
 * Approach: Use the modulo operator (%) to check if the remainder is 0.
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */
import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
        scan.close();
    }
}