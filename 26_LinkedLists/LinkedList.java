public class LinkedList{
    public static class Node{
        int data; //property
        Node next;

        public Node (int data) { //constructor
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;

    //methods
    public void addFirst (int data) {
        //step1 - create new node
        Node newNode = new Node(data);
        if ( head == null) {            //if ll is empty
            head = tail = newNode;
            return;
        }
        //step2- newNode's next - head
        newNode.next = head;
        //step3- head = newNode
        head = newNode;

    }
        public static void main(String[] args) {
            LinkedList ll = new LinkedList();
            ll.addFirst(10);
            ll.addFirst(20);
        }
    
}