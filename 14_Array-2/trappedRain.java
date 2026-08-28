// Time O(n)
public class trappedRain {

    public static int trappedRainwater(int height[]){

        int n = height.length;

        //calculate leftmax bountry - array
        int Leftmax[] = new int[n];
        Leftmax[0] = height[0];

        for(int i=1; i<n; i++){
            Leftmax[i] = Math.max(height[i], Leftmax[i-1]);
        }

        //calculate rightmax bountry -array
        int Rightmax[] = new int[n];
        Rightmax[n-1] = height[n-1];

        for(int i=n-2; i>=0; i--){
            Rightmax[i] = Math.max(height[i], Rightmax[i+1]);
        }

        //loop
        // waterlevel = min( rightmax[i], lefmax[i])-height[i]

        int total = 0;
        for(int i=0; i<n; i++){
            int waterlevel = Math.min(Leftmax[i], Rightmax[i])-height[i];

            total = total + waterlevel;

        }return total;

    }

    public static void main(String[] args) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println("total rainwater trapped : "+trappedRainwater(height));
    }
}


