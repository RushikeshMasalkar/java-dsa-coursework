// import java.util.Scanner;
public class creation {

    public static Boolean search(int matrix[][], int key){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(key==matrix[i][j]){
                    return true;
                }
            }
        }return false;
    }
    public static void main(String[] args) {
        // int arr[][] = new int[3][3];
        // int n =arr.length, m = arr[0].length;

        // //input
        // Scanner sc = new Scanner(System.in);
        // for(int i=0; i<n; i++){
        //     for(int j=0; j<m; j++){
        //         arr[i][j] = sc.nextInt();
        //     }
        // }
        // //output
        // for(int i=0; i<n; i++){
        //     for(int j=0; j<m; j++){
        //         System.out.print(arr[i][j]+" ");
        //     }System.out.println();
        // }
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}};
        int key = 5;
        System.out.println(search(matrix, key));

    }
}
