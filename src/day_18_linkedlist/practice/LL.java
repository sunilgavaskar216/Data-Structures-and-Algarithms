package day_18_linkedlist.practice;

public class LL {

    Node head;
    Node tail;
    int size;

    public LL() {
    }

    public void addFirst(int val) {
        size++;
        if (head == null) {
            this.head = new Node(val);
            this.tail = head;
            return;
        }
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int val) {
        size++;
        if (head == null) {
            this.head = new Node(val);
            this.tail = head;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = new Node(val);
        tail = current.next;
    }

    public boolean addAt(int val, int index) {
        if (head == null) {
            return false;
        }
        if (index == 0) {
            addFirst(val);
            return true;
        } else if (index == size) {
            addLast(val);
            return true;
        }
        Node current = head;
        for (int i = 1; i < index; i++) {
            current = current.next;
        }
        Node newNode = new Node(val, current.next);
        current.next = newNode;
        size++;
        return true;
    }

    public void print() {
        if (size == 0) {
            return;
        }
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    public int removeFirst() {
        if (head == null) {
            return -1;
        }
        int remove = head.val;
        head = head.next;
        size--;
        return remove;
    }

    public int removeLast() {
        if (head == null) {
            return -1;
        }
        if (head == tail) {
            return removeFirst();
        }
        Node current = head;
        for (int i = 1; i <= size - 2; i++) {
            current = current.next;
        }
        int remove = current.next.val;
        current.next = null;
        tail = current;
        size--;
        return remove;
    }

    public int removeAt(int index) {
        if (head == null) {
            return -1;
        }

        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        }

        Node current = head;
        for (int i = 1; i < index; i++) {
            current = current.next;
        }
        int remove = current.next.val;
        current.next = current.next.next;
        return remove;
    }

    public Node reverseLinkedList() {
        Node prev = null;
        Node pre = head;
        Node next = head.next;

        while (pre != null) {
            pre.next = prev;
            prev = pre;
            pre = next;
            if (next != null) {
                next = next.next;
            }
        }
        return prev;
    }

    void print(Node node) {
        Node current = node;

        while (node != null) {
            System.out.print(node.val + " ");
            node = node.next;
        }
    }

    public void bubbleSort(Node head, Node end) {
        if (head == null || head.next == null || head == end) {
            return;
        }

        Node curr = head;
        while (curr.next != end) {
            if (curr.val > curr.next.val) {
                int temp = curr.val;
                curr.val = curr.next.val;
                curr.next.val = temp;
            }
            curr = curr.next;
        }
        bubbleSort(head, curr);
    }

    public static void main(String[] args) {
        LL ll = new LL();
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.print();
        ll.addFirst(40);
        ll.print();

//        System.out.println(ll.removeFirst());
//        ll.print();
//
//        System.out.println(ll.removeLast());
//        ll.print();

//        System.out.println(ll.removeAt(3));
//        ll.print();

//        ll.print(ll.reverseLinkedList());
        ll.bubbleSort(ll.head,null);
        ll.print();

    }

}
