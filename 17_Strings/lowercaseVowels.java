//brute force, for finding lowercase Vowels in a given string
import java.util.Scanner;
public class lowercaseVowels{
    public static int countLowercase(String str){
        int count = 0;
        String vowels = "aeiou";
        for(int i=0; i<str.length(); i++){
            // for(int j=0; j<vowels.length(); j++){
            //     if(str.charAt(i)==vowels.charAt(j)){
            //         count++;
            //  }
            char ch = str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(countLowercase(str));
    }
}
