/*
 * JAVA NOTES: RECURSION
 *
 * Recursion is when a method calls itself to solve a smaller version of a
 * problem. Every recursive method needs:
 * 1. A base case: the condition that stops the calls.
 * 2. Progress toward the base case: each call must use a smaller problem.
 *
 * This file combines the examples from this folder:
 * descending and ascending numbers, factorial, sum of n numbers, and
 * removing duplicate characters.
 */

public class basic {
    // Print n, n - 1, ... 1. The call happens after printing n.
    public static void printDec(int n) {
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        printDec(n - 1);
    }

    // Print 1, 2, ... n. The call happens before printing n.
    public static void printInc(int n) {
        if (n <= 0) {
            return;
        }
        printInc(n - 1);
        System.out.print(n + " ");
    }

    // n! = n * (n - 1)! and 0! = 1.
    public static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // sum(n) = n + sum(n - 1), with sum(0) = 0.
    public static int sumOfn(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumOfn(n - 1);
    }

    // Keep the first occurrence of each lowercase letter.
    public static void removeDuplicates(String text, int index,
            StringBuilder result, boolean[] seen) {
        if (index == text.length()) {
            System.out.println(result);
            return;
        }

        char current = text.charAt(index);
        int letterIndex = current - 'a';
        if (letterIndex < 0 || letterIndex >= seen.length) {
            throw new IllegalArgumentException("This example accepts lowercase letters only.");
        }

        if (!seen[letterIndex]) {
            seen[letterIndex] = true;
            result.append(current);
        }
        removeDuplicates(text, index + 1, result, seen);
    }

    public static void main(String[] args) {
        int n = 5;

        System.out.print("Descending: ");
        printDec(n);
        System.out.println();

        System.out.print("Ascending: ");
        printInc(n);
        System.out.println();

        System.out.println("Factorial of " + n + ": " + factorial(n));
        System.out.println("Sum from 1 to " + n + ": " + sumOfn(n));

        System.out.print("Without duplicates: ");
        removeDuplicates("apnacloollage", 0, new StringBuilder(), new boolean[26]);
    }
}
