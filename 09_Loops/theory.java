/*
 * JAVA NOTES: LOOPS
 *
 * Loops repeat a block of code while a condition is true.
 *
 * for loop: best when the number of repetitions is known.
 * while loop: checks the condition before each repetition.
 * do-while loop: runs at least once, then checks the condition.
 * enhanced for loop: visits every item in an array or collection.
 *
 * break stops the loop immediately.
 * continue skips the current repetition and moves to the next one.
 */
public class theory {
    public static void main(String[] args) {
        // for loop
        System.out.print("For: ");
        for (int number = 1; number <= 5; number++) {
            System.out.print(number + " ");
        }
        System.out.println();

        // while loop
        System.out.print("While: ");
        int count = 1;
        while (count <= 3) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();

        // do-while runs once even when the condition is initially false.
        int value = 10;
        do {
            System.out.println("Do-while ran once.");
        } while (value < 5);

        // enhanced for loop
        int[] marks = {85, 90, 78};
        System.out.print("Enhanced for: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();

        // continue skips 3; break stops when 5 is reached.
        System.out.print("Control statements: ");
        for (int number = 1; number <= 7; number++) {
            if (number == 3) {
                continue;
            }
            if (number == 5) {
                break;
            }
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
