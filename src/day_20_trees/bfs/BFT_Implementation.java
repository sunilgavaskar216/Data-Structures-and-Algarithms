package day_20_trees.bfs;


import day_20_trees.AVL_or_SBT;

import java.util.LinkedList;
import java.util.Queue;

public class BFT_Implementation {

    static class Node {
        private Node left;
        private Node right;
        int value;
        int height;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public BFT_Implementation() {
    }

    public void insert(int value) {
        root = insert(root, value);

    }
        private Node insert(Node node, int value) {

        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else { // value >= node.value goes to the right
            node.right = insert(node.right, value);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return rotate(node);
    }

    public int height(Node node) {
        if (node == null) {
            return -1;
        } else {
            return node.height;
        }
    }

    private Node rotate(Node node) {
        int balance = height(node.left) - height(node.right);

        if (balance > 1) {
            int leftBalance = height(node.left.left) - height(node.left.right);
            if (leftBalance > 0) {
                return rotateRight(node);
            }
            if (leftBalance < 0) {
                node.left = rotateLeft(node.left);// changing the left node
                return rotateRight(node); // changing the parent node
            }
        }
        if (balance < -1) {
            int rightBalance = height(node.right.left) - height(node.right.right);
            if (rightBalance > 0) {
                node.right = rotateRight(node.right);
                return rotateLeft(node);
            }
            if (rightBalance < 0) {
                return rotateLeft(node); // changing the parent node
            }
        }
        return node;
    }

    private Node rotateRight(Node p) {
        Node c = p.left;
        Node t = c.right;

        c.right = p;
        p.left = t;

        p.height = Math.max(height(p.left), height(p.right));
        c.height = Math.max(height(c.left), height(c.right));

        return c;
    }

    private Node rotateLeft(Node p) {
        Node c = p.right;
        Node t = c.left;

        c.left = p;
        p.right = t;

        p.height = Math.max(height(p.left), height(p.right));
        c.height = Math.max(height(c.left), height(c.right));

        return c;
    }

    public void bfs() {
        Queue<Node> queue = new LinkedList<>();
        System.out.print(root.value);
        queue.add(root.left);
        queue.add(root.right);

        while (!queue.isEmpty() && queue.peek()!=null) {
            Node left = queue.poll();
            if(left.left!=null && left.right!=null){
                queue.add(left.left);
                queue.add(left.right);
                System.out.print(left.value);
            }
            Node right = queue.poll();
            if(right.left!=null && right.right!=null){
                queue.add(right.left);
                queue.add(right.right);
                System.out.print(right.value);
            }

        }
    }

    public static void main(String[] args) {
        BFT_Implementation bft = new BFT_Implementation();
        for(int i=1;i<=11;i++){
            bft.insert(i);
        }
        bft.bfs();
    }
}
