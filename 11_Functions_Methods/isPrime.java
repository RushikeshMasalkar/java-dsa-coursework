
import java.util.Scanner;
public class isPrime {
    public static boolean checkprime(int n) {
        if (n <= 1) {
            return false; // 0 and 1 are not prime numbers
        }             
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; // n is divisible by a number other than 1 and itself
            }
        }
        return true; // n is a prime number
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        boolean isPrime = checkprime(num);

        if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
        sc.close();
    }


}
