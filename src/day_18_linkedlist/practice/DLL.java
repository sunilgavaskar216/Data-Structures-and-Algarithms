package day_18_linkedlist.practice;

public class DLL {
    Node head;
    Node tail;
    int size;

    public DLL() {
    }

    public void addFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        if (head != null) {
            head.previous = node;
        }
        head = node;
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void addLast(int val) {
        if (size == 0) {
            addFirst(val);
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        Node newNode = new Node(val);
        current.next = newNode;
        newNode.previous = current;
        tail = newNode;
        size++;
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
        current.next.previous = newNode;
        current.next = newNode;
        newNode.previous = current;
        size++;
        return true;
    }

    public void printReverse() {
        if (size == 0) {
            return;
        }
        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.previous;
        }
        System.out.println();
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

    public static void main(String[] args) {
        DLL ll = new DLL();
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
        ll.print();
        ll.addFirst(40);
        ll.print();
    }
}
