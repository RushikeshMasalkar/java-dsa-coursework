
import java.util.ArrayList;

public class stackwAL {

    static class Stack {
        ArrayList<Integer> list = new ArrayList<>();

        // Check empty
        public boolean isEmpty() {
            return list.size() == 0;
        }
        // Push O(1)
        public void push(int data) {
            list.add(data);
        }
        // Pop O(1)
        public int pop() {
            if (isEmpty()) {
                return -1;
            }
            int val = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return val;
        }
        // Peek O(1)
        public int peek() {
            if (isEmpty()) {
                return -1;
            }
            return list.get(list.size() - 1);
        }
    }

    public static void main(String[] args) {

        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(0);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
