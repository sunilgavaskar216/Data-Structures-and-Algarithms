package day_20_trees.dfs;

public class ValidateBinarySearchTree {

    public boolean isValidBST(TreeNode root) {
        if(root == null){
            return false;
        }

        return isValidBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }
    private boolean isValidBST(TreeNode root,int min,int max){
        if(root ==null){
            return true;
        }

        if(root.val >= max || root.val <=min){
            return false;
        }

        return isValidBST(root.left,min,root.val) && isValidBST(root.right,root.val,max);
    }

    public static void main(String[] args) {
        int[] arr = new int[]{-10,-3,0,5,9};
//        int[] arr = new int[]{-10,-3,0,-55,9}; // false
        ConvertSortedArraytoBinarySearchTree test = new ConvertSortedArraytoBinarySearchTree();
        TreeNode root = test.sortedArrayToBST(arr);

        ValidateBinarySearchTree hey = new ValidateBinarySearchTree();
        System.out.println(hey.isValidBST(root));
    }
}
