public class circularLL {
    
    public static class SinglyCircularLL {
        public static class Node {
            int data;
            Node next;

            public Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        public static Node head;
        public static Node tail;
        public static int size;

        public void addFirst(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }

        public void addLast(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        public int removeFirst() {
            if (head == null) {
                System.out.println("List is empty");
                return Integer.MIN_VALUE;
            }
            if (size == 1) {
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }
            int val = head.data;
            head = head.next;
            tail.next = head;
            size--;
            return val;
        }

        public int removeLast() {
            if (head == null) {
                System.out.println("List is empty");
                return Integer.MIN_VALUE;
            }
            if (size == 1) {
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }
            Node temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            int val = tail.data;
            tail = temp;
            tail.next = head;
            size--;
            return val;
        }

        public void print() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            do {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println("(head)");
        }
    }

    public static class DoublyCircularLL {
        public static class Node {
            int data;
            Node next;
            Node prev;

            public Node(int data) {
                this.data = data;
                this.next = null;
                this.prev = null;
            }
        }

        public static Node head;
        public static Node tail;
        public static int size;

        public void addFirst(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                head.next = head;
                head.prev = head;
                return;
            }
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        }

        public void addLast(int data) {
            Node newNode = new Node(data);
            size++;
            if (head == null) {
                head = tail = newNode;
                head.next = head;
                head.prev = head;
                return;
            }
            newNode.prev = tail;
            newNode.next = head;
            tail.next = newNode;
            head.prev = newNode;
            tail = newNode;
        }

        public int removeFirst() {
            if (head == null) {
                System.out.println("List is empty");
                return Integer.MIN_VALUE;
            }
            if (size == 1) {
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }
            int val = head.data;
            head = head.next;
            head.prev = tail;
            tail.next = head;
            size--;
            return val;
        }

        public int removeLast() {
            if (head == null) {
                System.out.println("List is empty");
                return Integer.MIN_VALUE;
            }
            if (size == 1) {
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }
            int val = tail.data;
            tail = tail.prev;
            tail.next = head;
            head.prev = tail;
            size--;
            return val;
        }

        public void print() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            do {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println("(head)");
        }

        public void printReverse() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = tail;
            do {
                System.out.print(temp.data + " <-> ");
                temp = temp.prev;
            } while (temp != tail);
            System.out.println("(tail)");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== SINGLY CIRCULAR LINKED LIST ===");
        SinglyCircularLL scll = new SinglyCircularLL();
        
        scll.addFirst(3);
        scll.addFirst(2);
        scll.addFirst(1);
        scll.print();

        scll.addLast(4);
        scll.addLast(5);
        scll.print();

        System.out.println("Size: " + scll.size);

        scll.removeFirst();
        scll.print();

        scll.removeLast();
        scll.print();

        System.out.println("Final Size: " + scll.size);

        System.out.println("\n=== DOUBLY CIRCULAR LINKED LIST ===");
        DoublyCircularLL dcll = new DoublyCircularLL();
        
        dcll.addFirst(3);
        dcll.addFirst(2);
        dcll.addFirst(1);
        dcll.print();

        dcll.addLast(4);
        dcll.addLast(5);
        dcll.print();

        System.out.println("Size: " + dcll.size);

        dcll.removeFirst();
        dcll.print();

        dcll.removeLast();
        dcll.print();

        System.out.println("Print in Reverse:");
        dcll.printReverse();

        System.out.println("Final Size: " + dcll.size);
    }
}
