// staircase search O(n*m)

public class searchInSorted {
    public static Boolean SerachInSorted(int matrix[][], int key){
        // int row = 0, col = matrix[0].length-1; //this method is start search from top right element

        // while (row<=matrix.length-1 && col>=0) {
        //     if(matrix[row][col]==key){
        //         System.out.println("element foun at "+ row+ ", "+ col);
        //         return true;
        //     }else if(key< matrix[row][col]){
        //         col--;
        //     }else{
        //         row++;
        //     }
        // }return false;

        int row = matrix.length-1, col = 0; //this method is start search from left-bottem element

        while (row>=0 && col<=matrix[0].length) {
            if(matrix[row][col]==key){
                System.out.println("element foun at "+ row+ ", "+ col);
                return true;
            }else if(key< matrix[row][col]){
                row--;
            }else{
                col++;
            }
        }return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}};
        int key = 16;
        System.out.println(SerachInSorted(matrix, key));
        
    }
}
