/*
 * JAVA NOTES: CONDITIONAL STATEMENTS
 *
 * Conditional statements choose which code runs based on a boolean condition.
 *
 * if: runs code when a condition is true.
 * if-else: chooses between two blocks.
 * else-if: checks multiple conditions in order; the first true block runs.
 * nested if: places one condition inside another condition.
 * switch: compares one value with several case values. Use break to stop
 * execution from continuing into the next case. default handles no match.
 *
 * Conditions commonly use relational operators (>, <, ==, etc.) and logical
 * operators (&&, ||, !). A condition must produce true or false.
 */
public class ConditionalStatements {
    public static void main(String[] args) {
        // Simple if statement
        int age = 20;
        if (age >= 18) {
            System.out.println("The person is an adult.");
        }

        // if-else statement
        int number = 7;
        if (number % 2 == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        // else-if ladder
        int marks = 82;
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // Nested if with a logical condition
        boolean hasId = true;
        boolean hasTicket = true;
        if (hasId) {
            if (hasTicket) {
                System.out.println("Entry allowed.");
            } else {
                System.out.println("Ticket required.");
            }
        } else {
            System.out.println("ID required.");
        }

        // switch statement
        int dayNumber = 3;
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day number");
        }
    }
}
