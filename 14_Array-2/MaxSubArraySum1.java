//brute force method O(n3)

public class MaxSubArraySum1 {

    public static void maxsum(int arr[]){

        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){  //for start
            int start = i;
            for(int j=i; j<arr.length; j++){  // for end
                int end = j;
                currsum = 0;
                for(int k=start; k<=end; k++){ 
                    currsum += arr[k];
                    
                }
                if(maxsum<currsum){
                    maxsum = currsum;
                }
            }
        }System.err.println(maxsum);
    }
    
    public static void main(String[] args) {
    int numbers[] = {2, 4, 6, 8, 10};

    maxsum(numbers);
    }
}
