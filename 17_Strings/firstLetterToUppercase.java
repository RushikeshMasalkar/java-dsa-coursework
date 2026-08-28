public class firstLetterToUppercase {
    public static String toUppercase(String str){
        StringBuilder sb = new StringBuilder("");

        char ch =Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i=1; i<str.length(); i++){
            if(str.charAt(i)==' ' && i<str.length()-1 ){ // if the last char is empty space then also line will ex
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
    String fullname = "hi my name is rushikesh";
        System.out.println(toUppercase(fullname));
    }
}

