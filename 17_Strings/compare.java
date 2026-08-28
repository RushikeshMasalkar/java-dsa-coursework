public class compare {
    public static void main(String[] args) {
        String s1 = "rushikesh";   // this var points to "rushikesh" in heap memory
        String s2 = "rushikesh";   // this also points to same in heap memory
        String s3 = new String("rushikesh");  // this "new" create new rushikesh in memory

        if(s1==s3){ // not equal
            System.out.println("equal");
        }else{
            System.out.println("not equal");
        }

        if(s1.equals(s3)){ // equal
            System.out.println("equal");
        }else{
            System.out.println("not equal");
        }
        
    }
}
