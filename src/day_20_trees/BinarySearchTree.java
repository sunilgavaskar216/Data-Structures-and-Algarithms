package day_20_trees;

import com.sun.source.tree.Tree;
import day_20_trees.dfs.TreeNode;

public class BinarySearchTree {
    TreeNode root;

    void insert(int value) {
        if (this.root == null) {
            this.root = new TreeNode(value);
            return;
        }

        this.root = buildBinaryTree(root, value);
    }

    private TreeNode buildBinaryTree(TreeNode root, int value) {
        if (root == null) {
            return new TreeNode(value);
        }
        if (value < root.val) {
            root.left = buildBinaryTree(root.left, value);
        } else {
            root.right = buildBinaryTree(root.right, value);
        }

        root.height = Math.max(height(root.left), height(root.right)) + 1;
        return root;
    }

    private int height(TreeNode root) {
        if (root == null) {
            return -1;
        }
        return root.height;
    }

    public static void main(String[] args) {
        BinarySearchTree test = new BinarySearchTree();
        int[] arr = new int[]{5,1,2,3,4,6};
        for (int j : arr) {
            test.insert(j);
        }
        TreeNode root = new TreeNode();
        root.in(test.root);
    }
}
