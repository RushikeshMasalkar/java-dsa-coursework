// import java.util.Arrays;

// public class countingSort {

//     public static void CountingSort(int arr[]){
//         int  largest = Integer.MIN_VALUE;
//         for(int i=0; i<arr.length; i++){
//             largest = Math.max(arr[i], largest);
//         }
//         //count aray
//         int count[] = new int[largest+1];// kyu ki 0 include nhi hoga to +1 size ka banana padega
//         for(int i=0; i<arr.length; i++){
//             count[arr[i]]++;
//         }
//         //sorting
//         int j =0;
//         for(int i=0; i<count.length; i++){
//             while (count[i]>0) {
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }
//     }
//     public static void main(String[] args) {
//         int arr[] = {4, 3, 6, 8, 1,12, 45, 54, 32, 67, 89, 76};
//         CountingSort(arr);
//         System.err.println(Arrays.toString(arr));
//     }
// }
import java.util.*;
class CountingSortAll {
    public static void countingSort(int[] nums) {

        int n = nums.length;

        // Step 1: find min and max
        int min = nums[0];
        int max = nums[0];

        for (int i = 1; i < n; i++) {
            if (nums[i] < min) min = nums[i]; //finding minimum
            if (nums[i] > max) max = nums[i];
        }

        // Step 2: create frequency array with shifting
        int range = max - min + 1;
        int[] count = new int[range];

        // Step 3: store frequency (shift by min)
        for (int num : nums) {
            count[num - min]++;
        }

        // Step 4: rebuild sorted array
        int index = 0;
        for (int i = 0; i < range; i++) {
            while (count[i] > 0) {
                nums[index++] = i + min;
                count[i]--;
            }
        }
    }
    public static void main(String[] args) {
        int[] nums = {5, -2, 3, 0, -2, 1};
        countingSort(nums);
        System.out.println(Arrays.toString(nums));
    }
}