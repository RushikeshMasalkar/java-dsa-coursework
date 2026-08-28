// Reverse the number(not just printing the digits in reverse order in rev varable)

import java.util.Scanner;
public class reverse_the_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        
        int rev = 0;
        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;  //im
            num /= 10;
        }
        System.out.println(rev);
        sc.close();
    }
}


