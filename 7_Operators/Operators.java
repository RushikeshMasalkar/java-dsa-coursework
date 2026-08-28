/*
 * JAVA NOTES: OPERATORS
 *
 * Operators perform actions on values and variables.
 *
 * Arithmetic: +  -  *  /  %
 *   Use % to get the remainder. Integer division removes the decimal part.
 *
 * Relational: ==  !=  >  <  >=  <=
 *   These compare values and return true or false.
 *
 * Logical: &&  ||  !
 *   Use with boolean expressions. && means AND, || means OR, and ! means NOT.
 *
 * Assignment: =  +=  -=  *=  /=  %=
 *   These assign or update a variable.
 *
 * Unary: ++  --  +  -  !
 *   These work with one value. ++ adds one and -- subtracts one.
 *
 * Conditional (ternary): condition ? valueIfTrue : valueIfFalse
 *   It is a short form of a simple if-else choice.
 *
 * Bitwise: &  |  ^  ~  <<  >>
 *   These work on the individual bits of integer values.
 */
public class Operators {
    public static void main(String[] args) {
        int firstNumber = 17;
        int secondNumber = 5;

        // Arithmetic operators
        System.out.println("Addition: " + (firstNumber + secondNumber));
        System.out.println("Subtraction: " + (firstNumber - secondNumber));
        System.out.println("Multiplication: " + (firstNumber * secondNumber));
        System.out.println("Integer division: " + (firstNumber / secondNumber));
        System.out.println("Remainder: " + (firstNumber % secondNumber));

        // Relational operators
        System.out.println("Numbers are equal: " + (firstNumber == secondNumber));
        System.out.println("First is greater: " + (firstNumber > secondNumber));
        System.out.println("First is not smaller: " + (firstNumber >= secondNumber));

        // Logical operators
        boolean hasId = true;
        boolean hasTicket = false;
        System.out.println("Can enter: " + (hasId && hasTicket));
        System.out.println("Needs verification: " + (!hasId || !hasTicket));

        // Assignment operators
        int score = 10;
        score += 5;
        score *= 2;
        System.out.println("Updated score: " + score);

        // Unary operators
        int count = 3;
        count++;
        --count;
        System.out.println("Count after ++ and --: " + count);

        // Ternary operator
        String result = score >= 30 ? "Pass" : "Try again";
        System.out.println("Result: " + result);

        // Bitwise operators
        int leftBits = 6;  // 0110
        int rightBits = 3; // 0011
        System.out.println("Bitwise AND: " + (leftBits & rightBits));
        System.out.println("Bitwise OR: " + (leftBits | rightBits));
        System.out.println("Left shift: " + (leftBits << 1));
    }
}
