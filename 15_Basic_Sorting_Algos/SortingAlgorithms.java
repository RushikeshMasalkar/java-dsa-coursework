public class SortingAlgorithms {

    // ---------- BUBBLE SORT ----------
    // Repeatedly swap adjacent elements if they are in the wrong order
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // ---------- SELECTION SORT ----------
    // Find the smallest element and put it at the beginning, repeat
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // swap smallest found with first unsorted element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // ---------- INSERTION SORT ----------
    // Build sorted array one element at a time by inserting into correct position
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // ---------- HELPER TO PRINT ARRAY ----------
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // ---------- MAIN METHOD TO TEST ----------
    public static void main(String[] args) {
        int[] arr1 = {5, 2, 9, 1, 5, 6};
        bubbleSort(arr1);
        System.out.print("Bubble Sort: ");
        printArray(arr1);

        int[] arr2 = {5, 2, 9, 1, 5, 6};
        selectionSort(arr2);
        System.out.print("Selection Sort: ");
        printArray(arr2);

        int[] arr3 = {5, 2, 9, 1, 5, 6};
        insertionSort(arr3);
        System.out.print("Insertion Sort: ");
        printArray(arr3);
    }
}