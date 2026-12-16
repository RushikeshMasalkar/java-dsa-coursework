import java.util.*;

public class cyclicTwoSum {
    public static int findBP(ArrayList<Integer> list){  //finding the breaking point
        int bp=0;
        for(int i=0; i<list.size()-1; i++){
            if(list.get(i) > list.get(i+1)){
                bp = i;
            }
        }return bp;
    }
    public static boolean twoSum(ArrayList<Integer> list, int target){

        int bp = findBP(list);
        int lp = bp+1;
        int rp = bp;
        int n = list.size();

        while(lp != rp){
            //case 1
            if(list.get(lp) + list.get(rp) == target) {
                return true;
            }

            else if (list.get(lp) + list.get(rp) < target) {
                lp = (lp+1) % n;                           //////
            } else {
                rp = (n+rp-1) % n;                         //////  
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        
        list.add(7);  
        list.add(8);
        list.add(9);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        System.out.println(twoSum(list, 100));
    }
}
