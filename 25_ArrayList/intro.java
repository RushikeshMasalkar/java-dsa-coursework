import java.util.ArrayList;

public class intro {
    public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }

    public static void main(String[] args) {
        
        //ClassName objectName = new ClassName();-+
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        //Add Element             O(1)
        //Get Element             O(1)
        //Remove Element          O(n)
        //Set Elemenet at Index   O(n)
        //Contains Element        O(n)

        list.add(1);  // O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.err.println(list);

        list.add(1, 9);  // O(n)  increate the lenght, and push elemt
        System.err.println(list);

        swap(list, 1, 3);

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

    }
}
