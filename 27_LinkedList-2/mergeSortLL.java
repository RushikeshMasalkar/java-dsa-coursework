
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class mergeSortLL {

    // Merge Sort
    public Node mergeSort(Node head) {

        if (head == null || head.next == null) {
            return head;
        }
        //Find middle
        Node mid = getMid(head);

        //Divide into two halves
        Node rightHead = mid.next;
        mid.next = null;

        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        //Merge sorted halves
        return merge(left, right);
    }

    public Node getMid(Node head) {

        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public Node merge(Node head1, Node head2) {

        Node newNode = new Node(-1);
        Node temp = newNode;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
            } 
            else {
                temp.next = head2;
                head2 = head2.next;
            }

            temp = temp.next;
        }
        // Attach remaining nodes
        if (head1 != null) {
            temp.next = head1;
        }
        if (head2 != null) {
            temp.next = head2;
        }

        return newNode.next;
    }

    // Print linked list
    public void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        mergeSortLL obj = new mergeSortLL();

        Node head = new Node(40);
        head.next = new Node(10);
        head.next.next = new Node(30);
        head.next.next.next = new Node(20);
        head.next.next.next.next = new Node(50);

        System.out.println("Before sorting:");
        obj.printList(head);

        head = obj.mergeSort(head);

        System.out.println("After sorting:");
        obj.printList(head);
    }
}
