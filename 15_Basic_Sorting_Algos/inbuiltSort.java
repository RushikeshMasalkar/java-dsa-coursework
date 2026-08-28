import java.util.*;
public class inbuiltSort {
    public static void print(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }System.out.println();
    }

    public static void main(String[] args) {
        Integer arr[] = {4, 3, 6, 8, 1};

        //inbulit sorting functions:
        Arrays.sort(arr);                           //increasing order
        Arrays.sort(arr, 1, 4);
        Arrays.sort(arr, Collections.reverseOrder());//isko INTEGER object chahiye
                                                    // decreasing order, 4th index not included
        Arrays.sort(arr, 1, 4, Collections.reverseOrder());

        
    }
}