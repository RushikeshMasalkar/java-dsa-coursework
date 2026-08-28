/*
 * JAVA NOTES: VARIABLES AND DATA TYPES
 *
 * A variable is a named memory location used to store a value.
 * Syntax:
 *     dataType variableName = value;
 *
 * Example:
 *     int age = 20;
 *
 * Java is statically typed: every variable must have a data type, and its
 * type cannot change after declaration.
 *
 * Primitive data types:
 *   byte    1 byte   whole numbers from -128 to 127
 *   short   2 bytes  whole numbers from -32,768 to 32,767
 *   int     4 bytes  whole numbers; commonly used for integers
 *   long    8 bytes  large whole numbers; use L with a literal
 *   float   4 bytes  decimal numbers; use f with a literal
 *   double  8 bytes  decimal numbers; default type for decimal literals
 *   char    2 bytes  one character, written in single quotes
 *   boolean          true or false
 *
 * Reference data types store a reference to an object. Examples include
 * String, arrays, and user-defined classes.
 *
 * Type conversion:
 *   Widening conversion happens automatically:
 *       int number = 25;
 *       double decimal = number;
 *   Narrowing conversion needs an explicit cast and may lose data:
 *       double price = 99.99;
 *       int wholePrice = (int) price;
 *
 * Naming rules:
 *   - Names may contain letters, digits, underscore, and dollar sign.
 *   - A name cannot begin with a digit.
 *   - Java keywords cannot be used as names.
 *   - Use camelCase for variables, such as studentName.
 *   - Constants are usually written in UPPER_SNAKE_CASE and use final.
 */
public class VariablesAndDataTypes {
    public static void main(String[] args) {
        // Whole-number types
        byte smallNumber = 100;
        short mediumNumber = 30_000;
        int students = 45;
        long population = 8_000_000_000L;

        // Decimal types
        float temperature = 36.5f;
        double pi = 3.14159265359;

        // Character and boolean types
        char grade = 'A';
        boolean isJavaFun = true;

        // Reference data type
        String studentName = "Ravi";

        System.out.println("Student: " + studentName);
        System.out.println("Grade: " + grade);
        System.out.println("Students: " + students);
        System.out.println("Population: " + population);
        System.out.println("Temperature: " + temperature);
        System.out.println("Pi: " + pi);
        System.out.println("Java is fun: " + isJavaFun);
        System.out.println("Small number: " + smallNumber);
        System.out.println("Medium number: " + mediumNumber);

        // Widening conversion: int to double happens automatically.
        int marks = 90;
        double marksAsDecimal = marks;
        System.out.println("Widening conversion: " + marksAsDecimal);

        // Narrowing conversion: double to int needs an explicit cast.
        double exactPrice = 99.99;
        int roundedDownPrice = (int) exactPrice;
        System.out.println("Narrowing conversion: " + roundedDownPrice);

        // final creates a constant whose value cannot be reassigned.
        final double GST_RATE = 0.18;
        double productPrice = 1_000.0;
        double gst = productPrice * GST_RATE;
        System.out.println("GST: " + gst);

        // The compiler infers the type of a local variable declared with var.
        // var still has a fixed type; it is not dynamic typing.
        var message = "Hello, Java";
        System.out.println(message);
    }
}
