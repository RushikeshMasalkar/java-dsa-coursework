/*
 * JAVA NOTES: FUNCTIONS / METHODS
 *
 * A method is a reusable block of code that performs a specific task.
 *
 * Syntax:
 * returnType methodName(parameters) {
 *     // statements
 *     return value;
 * }
 *
 * void methods do not return a value.
 * Parameters receive values passed to a method.
 * Method overloading means using the same method name with different parameters.
 * Java passes arguments by value, so a method receives a copy of each argument.
 */
public class theory {
    // A void method performs an action without returning a value.
    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // A method can accept parameters and return a result.
    public static int add(int first, int second) {
        return first + second;
    }

    // Method overloading: the parameter types are different.
    public static double add(double first, double second) {
        return first + second;
    }

    public static void main(String[] args) {
        greet("Java");

        int integerSum = add(5, 10);
        System.out.println("Integer sum: " + integerSum);

        double decimalSum = add(5.5, 10.5);
        System.out.println("Decimal sum: " + decimalSum);
    }
}