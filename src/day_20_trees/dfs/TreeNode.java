package day_20_trees.dfs;

import java.util.LinkedList;

import java.util.Queue;

public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;
    public int height;

    public TreeNode next;

    public TreeNode() {
    }

    public TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    public TreeNode buildLevelOrderTree(int[] values) {
        if (values.length == 0) {
            return null;
        }
        TreeNode treeNode = new TreeNode(values[0]);
        int i = 1;
        Queue<TreeNode> nodes = new LinkedList<>();
        nodes.offer(treeNode);
        while (i < values.length) {
            TreeNode current = nodes.poll();
            // Add left child
            current.left = new TreeNode(values[i++]);
            nodes.offer(current.left);
            // Add right child
            if (i < values.length) {
                current.right = new TreeNode(values[i++]);
                nodes.offer(current.right);
            }

        }
        return treeNode;
    }

    public void printInOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        int i = 1;
        Queue<TreeNode> nodes = new LinkedList<>();
        nodes.offer(node);
        while (!nodes.isEmpty()) {
            TreeNode current = nodes.poll();
            // Add left child
            System.out.print(current.val + " ");
            if (current.left != null) {
                nodes.offer(current.left);
            }
            if (current.right != null) {
                nodes.offer(current.right);
            }
        }
        System.out.println();
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }
        return root;
    }

    public TreeNode inOrder(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode left = inOrder(root.left);
        if (left != null) {
            System.out.print(left.val + " ");
        }
        System.out.print(root.val + " ");

        return inOrder(root.right);
    }

    public TreeNode preOrder(TreeNode root) {
        if (root == null) {
            return null;
        }

        System.out.print(root.val+ " ");
        TreeNode left = preOrder(root.left);
        if (left != null) {
            System.out.print(left.val+ " ");
        }
        return preOrder(root.right);
    }

    public TreeNode postOrder(TreeNode root){
        if(root == null){
            return null;
        }
        TreeNode left = preOrder(root.left);
        if (left != null) {
            System.out.print(left.val+ " ");
        }
        TreeNode right = preOrder(root.right);
        if (right != null) {
            System.out.print(right.val+ " ");
        }
        System.out.println(root.val+ " ");

        return null;
    }

    public void in(TreeNode root){
        if(root==null){
            return;
        }
        in(root.left);
        System.out.print(root.val+" ");
        in(root.right);
    }
    public void pre(TreeNode root){
        if(root==null){
            return;
        }
        System.out.print(root.val+" ");
        pre(root.left);
        pre(root.right);
    }
    public void post(TreeNode root){
        if(root==null){
            return;
        }
        post(root.left);
        post(root.right);
        System.out.print(root.val+" ");
    }
}
