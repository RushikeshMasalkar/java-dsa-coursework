public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("");
        for(char ch='A'; ch<='Z'; ch++){
            sb.append(ch + " ");  //O(26)
                                                            // we cant do this in string--substr += str.charAt(i)
                                                            //-- O(n2)
        }System.out.println(sb);
    }
}
