import java.util.*;
class Solution {
    public static List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle = new ArrayList<>();//empty itially, we will be adding rows one by one

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    row.add(1);  // edges
                } else {           //formula for middle elements
                    int val =  
                        triangle.get(i - 1).get(j - 1)
                      + triangle.get(i - 1).get(j);

                    row.add(val);
                }
            }
            triangle.add(row);
        }
        return triangle;
    }
    public static void main(String[] args) {
        int numRows = 3;
        System.out.println(generate(numRows));
    }
}