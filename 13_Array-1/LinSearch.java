
public class LinSearch {

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] marks = {97, 98, 99, 100, 101};
        int key = 1110;
        
        int index = linearSearch(marks, key);


        if (index != -1) {
            System.out.println(key + " found at index: " + index);
        } else {
            System.out.println(key + " not found in the array.");
        }
    }
}
