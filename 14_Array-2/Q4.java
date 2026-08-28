public class Q4 {
    public static int waterTrapping(int height[]){
        int n = height.length;
        //leftmax array
        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for(int i=1; i<n; i++){
            leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }

        //rightmax array
        int rightmax[] = new int[n];
        rightmax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--){
            rightmax[i] = Math.max(height[i], rightmax[i+1]);
        }

        //loop for calculating water trap
        int totaltrap = 0;
        for(int i=0; i<n; i++){
            int currtrap = Math.min(rightmax[i], leftmax[i]) - height[i];
            
            totaltrap += currtrap;
        }
        return totaltrap;
    }
    public static void main(String[] args) {
        int height[] = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        System.out.println("total water trapped : "+ waterTrapping(height));
    }
}
