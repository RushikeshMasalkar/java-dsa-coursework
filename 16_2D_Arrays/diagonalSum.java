public class diagonalSum {
    public static int DiagonalSum(int matrix[][]){

        //brute force method O(n^2)
        int sum = 0;
        // for(int i=0; i<matrix.length; i++){
        //     for(int j=0; j<matrix[0].length; j++){
        //         if(i==j){                         //PD
        //             sum+=matrix[i][j];
        //         }else if (i+j==matrix.length-1){  //SD
        //             sum+=matrix[i][j];
        //         }
        //     }
        // }
        // return sum;

        //new method O(n):
        
        for(int i=0; i<matrix.length; i++){
            sum+= matrix[i][i];            //PD

            if(i!= matrix.length-1-i){     //SD // this contion is to avoid middle elem(i!=j)
                sum+= matrix[i][matrix.length-1-i];
            }
        }return sum;

    }
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 16}};
        System.out.println(DiagonalSum(matrix));
    }    
}
