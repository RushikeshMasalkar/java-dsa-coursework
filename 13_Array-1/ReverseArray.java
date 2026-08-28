public class ReverseArray {

    public static void Reverse(int arr[]){

     int first = 0, last = arr.length-1;

        while (first<last){
            
            //swap
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;

            first++;
            last--;
        }
    }

    public static void main(String[] args) {
        int arr[] = {2, 4, 1, 54, 76, 3, 7};
    
        Reverse(arr);
        
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+ ", ");
        }
       
    }
}
