package day_20_trees.dfs;

public class ConvertSortedArraytoBinarySearchTree {
    public TreeNode sortedArrayToBST(int[] nums) {
        return binaryTree(nums,0,nums.length-1);
    }

    private TreeNode binaryTree(int[] nums, int left, int right) {
        if(left>right){
            return null;
        }
        int mid = (left+right)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left=binaryTree(nums,left,mid-1);
        root.right=binaryTree(nums,mid+1,right);

        return root;
    }

    public static void main(String[] args) {
        ConvertSortedArraytoBinarySearchTree test = new ConvertSortedArraytoBinarySearchTree();
        int[] arr = new int[]{-10,-3,0,5,9};
        TreeNode root = test.sortedArrayToBST(arr);
        root.inOrder(root); System.out.println();
        root.preOrder(root); System.out.println();
        root.postOrder(root); System.out.println();

        System.err.println("VOID METHOD");
        root.in(root); System.out.println();
        root.pre(root); System.out.println();
        root.post(root); System.out.println();

    }
}
