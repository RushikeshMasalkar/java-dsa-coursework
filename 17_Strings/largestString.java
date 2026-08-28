public class largestString {
    public static void main(String[] args) {
        String fruits[]  = {"mango", "banana", "apple"};

        String largest = fruits[0];
        for(int i=1; i<fruits.length; i++){
            if(largest.compareTo(fruits[i]) < 0){ //compareToIgnoreCase ignore the cases upper or lower direct comaprison
                largest = fruits[i];
            }
        }System.out.println(largest);
    }
}      //.compareTo comapre the two strings alphabetaclly if the first smaller then return -ve
