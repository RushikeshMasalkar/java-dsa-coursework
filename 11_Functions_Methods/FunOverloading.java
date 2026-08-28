
public class FunOverloading {

    // Method to sum two integers
    public static int sum(int a, int b) {
        return a + b;
    }

    // Method to sum two doubles
    public static double sum(double a, double b) {
        return a + b;
    }

    // Method to sum three integers
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    public static void main(String[] args) {
        System.out.println(sum(5, 10)); // Output: 15
        System.out.println(sum(5.5, 10.5)); // Output: 16.0
        System.out.println(sum(5, 10, 15)); // Output: 30
    }

    
}
