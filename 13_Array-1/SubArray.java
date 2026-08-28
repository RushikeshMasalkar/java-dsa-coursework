public class SubArray {
    public static void PrintSubArray(int arr[]){
        for(int i=0; i<arr.length; i++){  //for start
            int start = i;
            for(int j=i; j<arr.length; j++){  // for end
                int end = j;
                for(int k=start; k<=end; k++){  //for just printing start to end
                    System.out.print(arr[k]+ " ");
                    
                }System.err.println();
            }
        }System.err.println();
    }
    public static void main(String[] args) {
        
        int arr[] = {2, 4, 6, 8, 10};
        PrintSubArray(arr);
    }
}
