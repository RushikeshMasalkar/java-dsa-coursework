public class palindromeCheck {
    public static Boolean isPalidrome(String str){
        for(int i=0; i<str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){   //imp
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "racecar";
        String str2 = "madam";
        String str3 = "rushikesh";
        System.out.println(isPalidrome(str1));

    }
}
