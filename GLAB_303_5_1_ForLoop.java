package GLAB303_5_1;

import java.util.Scanner;

public class GLAB_303_5_1_ForLoop {

    public static void main(String[] args) {

        example1_printTextFiveTimes();
        example2_sumNaturalNumbers();
        example3_palindrome();
        example4_pyramid();
    }

    // ------------------------------------------------------------
    // Example 1: Display a Text Five Times
    // ------------------------------------------------------------
    public static void example1_printTextFiveTimes() {
        System.out.println("----- Example 1: Print Text Five Times -----");

        int n = 5;

        for (int i = 1; i <= n; ++i) {
            System.out.println("Java is fun");
        }

        System.out.println();
    }

    // ------------------------------------------------------------
    // Example 2: Display Sum of n Natural Numbers
    // ------------------------------------------------------------
    public static void example2_sumNaturalNumbers() {
        System.out.println("----- Example 2: Sum of Natural Numbers -----");

        int sum = 0;
        int n = 1000;

        for (int i = 1; i <= n; ++i) {
            sum += i;   // sum = sum + i
        }

        System.out.println("Sum = " + sum);
        System.out.println();
    }

    // ------------------------------------------------------------
    // Example 3: Palindrome Check
    // ------------------------------------------------------------
    public static void example3_palindrome() {
        System.out.println("----- Example 3: Palindrome -----");

        Scanner in = new Scanner(System.in);

        String original, reverse = "";

        System.out.println("Enter a string/number to check if it is a palindrome:");
        original = in.nextLine();

        int length = original.length();

        for (int i = length - 1; i >= 0; i--) {
            reverse = reverse + original.charAt(i);
        }

        if (original.equals(reverse)) {
            System.out.println("Entered string/number is a palindrome.");
        } else {
            System.out.println("Entered string/number isn't a palindrome.");
        }

        System.out.println();
    }

    // ------------------------------------------------------------
    // Example 4: Pyramid (Nested For Loop)
    // ------------------------------------------------------------
    public static void example4_pyramid() {
        System.out.println("----- Example 4: Pyramid -----");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println(); // new line
        }
    }
}