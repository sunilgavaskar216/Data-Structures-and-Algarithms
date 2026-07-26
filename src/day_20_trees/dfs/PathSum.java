package day_20_trees.dfs;

public class PathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root ==null){
            return false;
        }
        if(root.val == targetSum && root.left==null && root.right==null){
            return true;
        }
        return hasPathSum(root.left,targetSum-root.val) ||
        hasPathSum(root.right,targetSum-root.val);
    }
    public static void main(String[] args) {
        // Create tree
        /*
                  5
                 / \
                4   8
               /   / \
              11  13  4
             /  \      \
            7    2      1
        */
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);

        PathSum ps = new PathSum();

        int target1 = 22;
        int target2 = 26;
        int target3 = 18;

//        System.out.println("Path sum " + target1 + ": " + ps.hasPathSum(root, target1)); // true
//        System.out.println("Path sum " + target2 + ": " + ps.hasPathSum(root, target2)); // true
        System.out.println("Path sum " + target3 + ": " + ps.hasPathSum(root, target3)); // false
    }
}
