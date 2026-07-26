package day_20_trees.dfs;

public class BinaryTreeMaximumPathSum {

    int sum = 0;

    public int maxPathSum(TreeNode root) {

        helper(root);
        return sum;
    }

    private int helper(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(0, helper(root.left));
        int right = Math.max(0, helper(root.right));
        sum = Math.max(sum, left + right + root.val);

        return Math.max(left, right) + root.val;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(-10);
        root.left =new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left=new TreeNode(15);
        root.right.right= new TreeNode(7);

        BinaryTreeMaximumPathSum test = new BinaryTreeMaximumPathSum();
        System.out.println(test.maxPathSum(root));
    }
}
