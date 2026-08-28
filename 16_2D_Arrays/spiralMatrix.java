import java.util.ArrayList;
import java.util.List;

public class spiralMatrix {
    public static List<Integer> SpiralMatrix(int matrix [][]){
        // int SR=0;
        // int ER=matrix.length-1;
        // int SC=0;
        // int EC=matrix[0].length-1;
        // while (SR<=ER && SC<=EC) {
        //     //top
        //     for(int j=SC; j<=EC; j++){
        //         System.out.print(matrix[SR][j]+ " ");
        //     }
        //     //right
        //     for(int i=SR+1; i<=ER; i++){
        //         System.out.print(matrix[i][EC]+" ");
        //     }
        //     //bottem
        //     for(int j=EC-1; j>=SC; j--){
        //         if(SR==ER){           ////condition
        //             break;
        //         }
        //         System.out.print(matrix[ER][j]+" ");
        //     }
        //     //left
        //     for(int i=ER-1; i>=SR+1; i-- ){   //important, confusing
        //         if(SC==EC){                   //condition
        //             break;
        //         }                             
        //         System.out.print(matrix[i][SC]+" ");
        //     }
        //     SR++;
        //     SC++;
        //     ER--;
        //     EC--;

        // }
        List<Integer> result = new ArrayList<>();
        
        int sr = 0, sc = 0;
        int er = matrix.length - 1;
        int ec = matrix[0].length - 1;
        
        while (sr <= er && sc <= ec) {
            
            // Top row → left to right
            for (int j = sc; j <= ec; j++) {
                result.add(matrix[sr][j]);
            }
            sr++;
            // Right col → top to bottom
            for (int i = sr; i <= er; i++) {
                result.add(matrix[i][ec]);
            }
            ec--;
            // Bottom row → right to left
            if (sr <= er) {
                for (int j = ec; j >= sc; j--) {
                    result.add(matrix[er][j]);
                }
                er--;
            }
            // Left col → bottom to top
            if (sc <= ec) {
                for (int i = er; i >= sr; i--) {
                    result.add(matrix[i][sc]);
                }
                sc++;
            }
        }
        
        return result;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}};

        SpiralMatrix(matrix);
    }
}
