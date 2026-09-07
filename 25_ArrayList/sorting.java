import java.util.*;
public class sorting {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        
        list.add(4);  // O(1)
        list.add(6);
        list.add(1);
        list.add(48);
        list.add(7);

        System.out.println(list);
        Collections.sort(list);  //ascending
        System.out.println(list);

        //descending
        Collections.sort(list, Collections.reverseOrder());
        //Comarator  -fnx logic
        System.out.println(list);
    }
}
