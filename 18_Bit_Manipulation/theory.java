/*
 * JAVA NOTES: BIT MANIPULATION
 *
 * Every integer is stored as bits: 0s and 1s.
 * For example, decimal 5 is binary 101 (4 + 0 + 1).
 *
 * &  AND:     1 only when both bits are 1.
 * |  OR:      1 when at least one bit is 1.
 * ^  XOR:     1 when the two bits are different.
 * ~  NOT:     flips every bit (0 becomes 1 and 1 becomes 0).
 * << left shift:  moves bits left; usually multiplies by 2.
 * >> right shift: moves bits right; usually divides by 2.
 *
 * Bit positions start at 0 from the right side.
 * Example: in 101, position 0 is 1, position 1 is 0, and position 2 is 1.
 */
public class theory {
    public static void showOperationResults(int first, int second) {
        System.out.println("first  = " + first + " (" + Integer.toBinaryString(first) + ")");
        System.out.println("second = " + second + " (" + Integer.toBinaryString(second) + ")");
        System.out.println("first & second = " + (first & second));
        System.out.println("first | second = " + (first | second));
        System.out.println("first ^ second = " + (first ^ second));
        System.out.println();
    }

    // Check a bit with a mask. (1 << position) creates a 1 at that position.
    public static boolean isBitSet(int number, int position) {
        return (number & (1 << position)) != 0;
    }

    public static int setBit(int number, int position) {
        return number | (1 << position);
    }

    public static int clearBit(int number, int position) {
        return number & ~(1 << position);
    }

    public static int updateBit(int number, int position, int bitValue) {
        if (bitValue == 1) {
            return setBit(number, position);
        }
        return clearBit(number, position);
    }

    public static void main(String[] args) {
        // 5 is 101 and 6 is 110, so the operations are easier to understand in binary.
        showOperationResults(5, 6);

        int number = 5; // binary 101
        System.out.println("5 << 1 = " + (number << 1));
        System.out.println("5 >> 1 = " + (number >> 1));
        System.out.println("~5 = " + (~number));
        System.out.println();

        // The bits of 5 are: position 2 = 1, position 1 = 0, position 0 = 1.
        System.out.println("Bit 2 of 5 is set: " + isBitSet(number, 2));
        System.out.println("Set bit 1: " + setBit(number, 1));       // 101 -> 111 = 7
        System.out.println("Clear bit 2: " + clearBit(number, 2));     // 101 -> 001 = 1
        System.out.println("Update bit 0 to 0: " + updateBit(number, 0, 0)); // 101 -> 100 = 4
    }
}