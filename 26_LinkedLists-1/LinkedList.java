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
    public static int size;

    //methods
    public void addFirst (int data) {  //O(1)
        //step1 - create new node
        Node newNode = new Node(data);
        size++;
        if ( head == null) {            //if ll is empty
            head = tail = newNode;
            return;
        }
        //step2- newNode's next - head
        newNode.next = head;
        //step3- head = newNode
        head = newNode;
    }
    public void addLast (int data) {   //O(1)
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void add(int idx, int data) {  //O(n)
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while (i < idx-1) {
            temp = temp.next;
            i++;
        }
        //i = idx-1; i=prev-where we want to insert
        newNode.next = temp.next;  
        temp.next = newNode;
    } 

    public int removeFirst() {   // O(1)
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;  //main step
        size --;
        return val;
    }

    public int removeLast() {  // O(n)
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            return val;
        }
        Node prev = head;
        for (int i=0; i<size-2; i++) { //--n steps
            prev = prev.next;
        }

        int val = prev.next.data; //tail.data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    public int itrSearch(int key) {  //O(n)
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) {  //key found
                return i;
            }

            temp = temp.next;
            i++;
        }
        //key not found
        return -1;
    }
    public int helper (Node head, int key) {  //O(n) , //O(n)
        if (head ==null) {       //bc 1
            return -1;
        }
        if (head.data == key) {  //bc 2
            return 0;
        }
        int idx = helper(head.next, key);

        if (idx == -1) {     // If key is not found
            return -1;
        }
        return idx + 1; ///IMP step
    }
    public int recSearch(int key) {
        return helper(head, key);
    }
    public void reverse() {
        Node prev = null;
        Node curr = tail = head; //updated tail also
        Node next;
        while(curr != null) { 
            next = curr.next;  //curr ka jo next hai vo next Node hoga (yha node update ho rha)
            curr.next = prev;  //curr ke next me prev bharna hai (yha pointer/ref var update ho rha hai)
            prev = curr;
            curr = next;
        }
        head = prev;  //updating head at end
    }

    public void deleteNthFromEnd(int n) {
        //calculate size
        Node temp = head;
        int sz = 0;
        while(temp != null) {
            temp = temp.next;
            sz++;
        }

        if(n == sz) {  //means we want to delete head
            head = head.next;     //removeFirst
            return;
        }
        //sz-n        - form start (sz-n+1)th
        int i = 1;
        int idxToFind = sz-n;
        Node prev = head;
        while(i < idxToFind) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return ;
    }

    //fast slow approch
    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) { //false when one of the case false
            slow = slow.next; //+1
            fast = fast.next.next; //+2
        }
        return slow; //slow is the mid
    }
    public boolean checkPalindrome() {   //O(n), O(1)
        if(head == null || head.next == null) {
            return true;
        }
        //step-1 find the mid
        Node mid = findMid(head);

        //step-2 reverse 2nd half
        Node prev = null;
        Node curr = mid; 
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node right = prev;  //imp (head)
        Node left = head;   //imp (head)

        //step-3 check left and right half
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(10);
        ll.addLast(50);
        ll.add(2, 3);
        ll.print();                            //print
        ll.removeFirst();
        ll.removeLast();
        ll.print();                           //print
        System.out.println(ll.itrSearch(3));
        System.out.println(ll.recSearch(3));
        ll.reverse();         //reverse ll
        ll.print();                           //print
        ll.deleteNthFromEnd(2);//delete nth from end
        ll.print();                           //print
        System.out.println(ll.size);
    }
    
}