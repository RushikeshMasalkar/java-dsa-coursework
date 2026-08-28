public class largest {
    public static int findLargest(int[] arr) {
        int largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int marks[] = {97, 98, 99, 100, 101};
        int largest = findLargest(marks);
        
        System.out.println("The largest element is: " + largest);
    }
}
