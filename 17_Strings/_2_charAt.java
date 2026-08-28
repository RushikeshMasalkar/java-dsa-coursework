public class _2_charAt {
    public static void main(String[] args) {

        //concatenation
        String str1 = "rushikesh";
        String str2 = "masalkar";
        String str3 = str1 + " " + str2;
        System.out.println(str3);

        //charAt method just like Arr[index];
        for(int i=0; i<str1.length(); i++){
            System.out.print(str1.charAt(i) +" ");
        }
    }
}
