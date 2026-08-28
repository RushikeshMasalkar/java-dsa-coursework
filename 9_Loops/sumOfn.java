import java.util.Scanner;

public class sumOfn {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        
        for(int i=1; i<=n; i++){
            sum+=i;
        }
        System.out.println("sum of first natural num up to n is : "+ sum);

        sc.close();
    }
    
}