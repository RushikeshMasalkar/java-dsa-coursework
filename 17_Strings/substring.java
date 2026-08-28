public class substring {
    public static String printSubstring(String str, int si, int ei) {
        String substr = "";
        for(int i=si; i<ei; i++){
          substr+= str.charAt(i);  //high complexity
        //substr.append(str.charAt(i));  This method (append) is for StringBuilder not for strings
        }
        return substr;
    }
    public static void main(String[] args) {
        String s = "rushikesh";
        System.out.println(printSubstring(s, 0, 5));
        }
}
