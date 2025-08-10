package day_20_trees;

public class CustomBinarySearchTree {

	class Node {
		private int value;
		private Node left;
		private Node right;
		private int height;

		Node(int value) {
			this.value = value;
		}

		public int getValue() {
			return this.value;
		}
	}

	private Node root;

	public CustomBinarySearchTree() {
	}

	public int height(Node node) {
		if (node == null) {
			return -1;
		} else {
			return node.height;
		}
	}

	public void display() {
		display(root, "Root node: ");
	}

	private void display(Node node, String details) {
		if (node == null) {
			return;
		}
		System.out.println(details + node.value+" height : "+node.height);
		display(node.left, "Left child node of: " + node.value + " is ");
		display(node.right, "Right child node of: " + node.value + " is ");

	}

	public void insert(int value) {
		if (isEmpty()) {
			root = new Node(value);
			return;
		}
		insert(root, value);
	}

	private Node insert(Node node, int value) {

		if (node == null) {
			return new Node(value);
		}
		if (value < node.value) {
			node.left = insert(node.left, value);
		} else { // value >= node.value goes to the right
			node.right = insert(node.right, value);
		}
		node.height = Math.max(height(node.left), height(node.right)) + 1;
		return node;
		/*
		 * if (value < node.value) { if (node.left == null) { node.left = new
		 * Node(value); } else { insert(node.left, value); } } else { if (node.right ==
		 * null) { node.right = new Node(value); } else { insert(node.right, value); } }
		 */
	}

	public boolean isBalanced() {
		return isBalanced(root);
	}

	private boolean isBalanced(Node node) {
		if (node == null) {
			return true;
		}
		return Math.abs(height(node.left) - height(node.right)) <= 1 
				&& isBalanced(node.left) && isBalanced(node.right);
	}

	
	public void insertSorted(int[] nums) {
		insertSorted(nums,0,nums.length);
	}
	private void insertSorted(int[] nums, int start, int end) {
		if(start>=end) {
			return;
		}
		int mid=(start+end)/2;
		insert(nums[mid]);
		insertSorted(nums,start,mid);
		insertSorted(nums,mid+1,end);
	}

	public void inOrder() {
		System.out.print("In order "+" ");
		inOrder(root);
		System.out.println();
	}
	private void inOrder(Node node) {
		if(node == null) {
			return;
		}
		inOrder(node.left);
		System.out.print(node.value+" ");
		inOrder(node.right);
	}
	public void preOrder() {
		System.out.print("Pre order "+" ");
		preOrder(root);
		System.out.println();
	}
	private void preOrder(Node node) {
		if(node == null) {
			return;
		}
		System.out.print(node.value+" ");
		preOrder(node.left);
		preOrder(node.right);
	}
	public void postOrder() {
		System.out.print("Post order "+" ");
		postOrder(root);
		System.out.println();
	}
	private void postOrder(Node node) {
		if(node == null) {
			return;
		}
		postOrder(node.left);
		postOrder(node.right);
		System.out.print(node.value+" ");
	}

	public boolean isEmpty() {
		return root == null;
	}

	public void displayPretty() {
		displayPretty(root, 0);
	}

	private void displayPretty(Node node, int level) {

		if (node == null) {
			return;
		}
		displayPretty(node.right, level + 1);
		if (level != 0) {
			for (int i = 0; i < level; i++) {
				System.out.print("|\t");
			}
			System.out.println("|---->" + node.value);
		} else {
			System.out.println(node.value);
		}
		displayPretty(node.left, level + 1);

	}
}
