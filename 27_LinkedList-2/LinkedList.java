public class LinkedList {

    public static class Node {
        int data; // property
        Node next;
        public Node(int data) { // constructor
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // methods
    public void addFirst(int data) { // O(1)
        // step1 - create new node
        Node newNode = new Node(data);
        size++;
        if (head == null) { // if ll is empty
            head = tail = newNode;
            return;
        }
        // step2- newNode's next - head
        newNode.next = head;
        // step3- head = newNode
        head = newNode;
    }

    public void addLast(int data) { // O(1)
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void print() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        int count = 0;
        while (temp != null && count < size) { // prevent infinite loop in cyclic list
            System.out.print(temp.data + "->");
            temp = temp.next;
            count++;
        }
        System.out.println("null");
    }

    // Create a cycle in the linked list
    // pos is the position (0-indexed) where tail should point
    // if pos == -1, no cycle is created
    public void createCycle(int pos) {
        if (head == null || pos < -1 || pos >= size) {
            System.out.println("Invalid position for cycle");
            return;
        }

        if (pos == -1) {
            tail.next = null;
            return;
        }

        // Find the node at position 'pos'
        Node temp = head;
        int i = 0;
        while (i < pos) {
            temp = temp.next;
            i++;
        }

        // Make tail point to this node
        tail.next = temp;
        System.out.println("Cycle created: tail points to node at position " + pos + " (data: " + temp.data + ")");
    }

    //Floyd's Cycle Detection (Slow-Fast pointer)
    public boolean hasCycle() { // O(n)
        if (head == null) {
            return false;
        }
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next; // +2
            if (slow == fast) {
                return true; // cycle detected
            }
        }
        return false; // no cycle
    }

    // Remove cycle from the lL
    public void removeCycle() { // O(n)
        if (head == null) {
            return;
        }

        // Step 1: Detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycleExists = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycleExists = true;
                break;
            }
        }
        if (!cycleExists) {
            System.out.println("No cycle to remove");
            return;
        }

        //step-2 find meeting point
        slow = head;

        if (slow == fast) {            // Cycle starts at head
            while (fast.next != slow) {
                fast = fast.next;
            }
            fast.next = null;
            return;
        }
        
        Node prev = null;       //keep track fro prev node of meeting pt
        while(slow != fast) {
            prev = fast;
            slow = slow.next; //+1
            fast = fast.next; //+1
        }
        //step-3 remove cycle
        prev.next = null;

    }
    public void zigZag(Node head) {

        //find mid (last node of first half)
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //reverse the second half
        Node curr = slow.next;
        slow.next = null;       //break the link
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // alternate merge
        Node right = prev;
        Node left = head;
        Node nextL, nextR;

        while (right != null && left != null) { //we can stop when right == null
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            right = nextR;
            left = nextL;
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        // Test 1: Create a simple linked list
        System.out.println("=== Test 1: Simple Linked List ===");
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        System.out.println("Has cycle? " + ll.hasCycle());

        // Test 2: Create a cycle
        System.out.println("\n=== Test 2: Create Cycle ===");
        ll.createCycle(2); // tail points to node at position 2 (data: 3)
        System.out.println("Has cycle? " + ll.hasCycle());

        // Test 3: Remove cycle
        System.out.println("\n=== Test 3: Remove Cycle ===");
        ll.removeCycle();
        System.out.println("Has cycle? " + ll.hasCycle());
        ll.print();

        // Test 4: Create cycle at head
        System.out.println("\n=== Test 4: Cycle at Head ===");
        ll.createCycle(0); // tail points to head
        System.out.println("Has cycle? " + ll.hasCycle());
        ll.removeCycle();
        System.out.println("Has cycle after removal? " + ll.hasCycle());
        ll.print();

        // Test 5: New list with cycle at different position
        System.out.println("\n=== Test 5: New List ===");
        LinkedList ll2 = new LinkedList();
        ll2.addLast(10);
        ll2.addLast(20);
        ll2.addLast(30);
        ll2.addLast(40);
        ll2.print();
        ll2.createCycle(1); // cycle at position 1
        System.out.println("Has cycle? " + ll2.hasCycle());
        ll2.removeCycle();
        ll2.print();

        System.out.println("\nSize: " + ll.size);
    }
}
