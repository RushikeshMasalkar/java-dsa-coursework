
//kadanes Algo  O(n)
public class MaxSubArraySum3 {

    public static void kadanes(int numbers[]){
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for(int i=0; i< numbers.length; i++){
            cs = cs + numbers[i];
            
            if(cs<0){
                cs = 0;
            }ms = Math.max(cs, ms);
        }   
        System.out.println(ms);
    }
    public static void main(String[] args) {
        int numbers[] = {15, -3, 4, -1, -2, 1, 5, -3}; //ans is 19

        kadanes(numbers);
    }
}
