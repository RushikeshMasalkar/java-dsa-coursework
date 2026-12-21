
import java.util.LinkedList; //JCF - optimized

public class LinkedLists {
    public static void main(String[] args) {
        
        //create
        LinkedList<Integer> ll = new LinkedList<>();

        //add
        ll.addLast(43);
        ll.addLast(50);
        ll.addFirst(23);
        ll.addFirst(12);

        //remove
        ll.removeFirst();
        ll.removeLast();

        System.out.println(ll);
    }
}
