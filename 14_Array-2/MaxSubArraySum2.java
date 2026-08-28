// prefix sum O(n2)
public class MaxSubArraySum2 {

    public static void MaxSubSum(int numbers[]) {
        
    //creating prefix array
    int prefix[] = new int[numbers.length];
    prefix[0] = numbers[0];
    for(int i=1; i<numbers.length; i++)
        prefix[i] = prefix[i-1] + numbers[i];


    int CurrSum = 0;
    int MaxSum = Integer.MIN_VALUE; 

    for(int i=0; i<numbers.length; i++){       //for start
        int start = i;
        for(int j=i; j<numbers.length; j++){   //for end
            int end = j;

            CurrSum = start == 0? prefix[end] :prefix[end] - prefix[start-1];

            if(MaxSum<CurrSum){
                MaxSum = CurrSum;
            }
        }
    }System.err.println(MaxSum);   //printing out of the loop

    
    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10};  //original Array

        MaxSubSum(numbers);          //calling the function
    }
}
