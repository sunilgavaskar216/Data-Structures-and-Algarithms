package day_20_trees.bfs;


import com.sun.source.tree.Tree;
import day_20_trees.dfs.TreeNode;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BFT {

    void printValuesUsingBFT(TreeNode node){
        if(node==null){
            return;
        }

//        Stack<TreeNode> nodes = new Stack<>();
        Queue<TreeNode> nodes = new LinkedList<>();
        nodes.offer(node);


        while(!nodes.isEmpty()){
            TreeNode current = nodes.poll();
            System.out.print(current.val+" ");
            if(current.left!=null){
                nodes.offer(current.left);
            }
            if(current.right!=null){
                nodes.offer(current.right);
            }
        }

    }
    public static void main(String[] args) {
        TreeNode node = new TreeNode(1);
        node.left = new TreeNode(2);
        node.right = new TreeNode(3);
        node.left.left = new TreeNode(4);
        node.left.right = new TreeNode(5);
        node.right.left = new TreeNode(6);
        node.right.right = new TreeNode(7);
        new BFT().printValuesUsingBFT(node);
    }
}
