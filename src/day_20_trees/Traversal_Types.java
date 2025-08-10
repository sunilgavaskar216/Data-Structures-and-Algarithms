package day_20_trees;

public class Traversal_Types {

	
	public static void main(String[] args) {
		CustomBinarySearchTree bst = new CustomBinarySearchTree();
		int[] arr = new int[] {10, 5, 15, 2, 7, 12, 20};
		for(int i=0;i<arr.length;i++) {
			bst.insert(arr[i]);
		}
		bst.inOrder();
		bst.preOrder();
		bst.postOrder();
	}
}
