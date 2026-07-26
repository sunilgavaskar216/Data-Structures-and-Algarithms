package day_20_trees.dfs;

public class DiameterOfBinaryTree {
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        findHeight(root);
        return diameter;
    }

    public int findHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = findHeight(root.left);
        int rightHeight = findHeight(root.right);
        int dia = leftHeight + rightHeight;
        diameter = Math.max(dia, diameter);
        return Math.max(leftHeight,rightHeight)+1;
    }

    public static void main(String[] args) {
        TreeNode node = new TreeNode();
        int[] arr = new int[]{1, 2, 3, 4, 5}; // false
        node.left = node.buildLevelOrderTree(arr);
        DiameterOfBinaryTree test = new DiameterOfBinaryTree();
        System.out.println(test.diameterOfBinaryTree(node.left));
    }
}
