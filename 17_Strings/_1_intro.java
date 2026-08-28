import java.util.Scanner;

public class _1_intro {
    public static void main(String[] args) {
        char arr[] = {'a', 'b', 'c', 'd'};
        String str1 = "rushikesh";
        String str2 = "rushikesh";
        String str3 = new String("rushikesh");

        //strings are immutable (cannot modify after creation)
        Scanner sc = new Scanner(System.in);
        String fullname = sc.nextLine();
        System.out.println(fullname.length());// in strings length is fun, etc we used brakets
        System.out.println(fullname);
        

    }
}
