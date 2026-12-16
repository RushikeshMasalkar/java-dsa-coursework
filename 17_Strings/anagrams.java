public class anagrams {
    public static boolean checkAnagrams(String s1, String s2){
        boolean isAnagrams = true;
        // int sum1=0;
        // int sum2=0;
        // if(s1.length()!=s2.length()){
        //     isAnagrams = false;
        // }else{

        //     for(int i=0; i<s1.length(); i++){
        //         sum1 += s1.charAt(i);
        //     }
        //     for(int i=0; i<s2.length(); i++){
        //         sum2 += s2.charAt(i);
        //     }
        // }
        // if(sum1!=sum2){
        //     isAnagrams = false;
        // }
        // return isAnagrams;
        // THIS GIVES WRONG RESULT; s1= 'az', s2="by"
        
        if(s1.length()!=s2.length()){
            isAnagrams = false;
        }else{
            s1.toLowerCase();
            s2.toLowerCase();
            char[] s1charArray = s1.toCharArray();
            char[] s2charArray = s2.toCharArray();
        }return isAnagrams;

    }
    public static void main(String[] args) {
        String s1 = "az";   
        String s2 = "by";     
        System.out.println(checkAnagrams(s1, s2));
    }
}
