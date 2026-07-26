package day_18_linkedlist.practice;

public class Node {
    int val;
    Node next;
    Node previous;

    public Node(int val){
        this.val=val;
    }
    public Node(int val,Node next){
        this.val=val;
        this.next=next;
    }
}
