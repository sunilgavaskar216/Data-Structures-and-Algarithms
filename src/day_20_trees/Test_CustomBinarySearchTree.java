package day_20_trees;

public class Test_CustomBinarySearchTree {

	public static void main(String[] args) {
//Time complexity 		insert=> O(log(n))
//Time complexity		search=> O(log(n))
//Time complexity		delete=> O(log(n))
		CustomBinarySearchTree bst = new CustomBinarySearchTree();
//		int[] arr = new int[] { 15,10,20,5,8,12 }; //unbalanced
//		int[] arr = new int[] { 15, 10, 20, 5, 8, 12, 21 };// balanced
		int[] arr = new int[] { 1,2,3,4,5,6,7 }; // sorted
		bst.insertSorted(arr);
//		for (int i = 0; i < arr.length; i++) {
//			bst.insert(arr[i]);
////			if the array is sorted then all values goes right side only
//		}
		bst.display();
//		bst.displayPretty();
		System.out.println(bst.isBalanced());
	}
}
