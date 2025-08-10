package day_20_trees;


public class AVL_or_SBT {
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

	public AVL_or_SBT() {
	}

	public int rootHeight() {
		return root.height;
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
		System.out.println(details + node.value + " height : " + node.height);
		display(node.left, "Left child node of: " + node.value + " is ");
		display(node.right, "Right child node of: " + node.value + " is ");

	}

	public void insert(int value) {
//		if (isEmpty()) {
//			root = new Node(value);
//			return;
//		}
//		insert(root, value);
		root = insert(root, value); // ✅ assign back
		/*
		 * What happens here: You check if the tree is empty — if yes, you create the
		 * root ✅.
		 * Otherwise, you call the recursive insert(Node node, int value) function, but
		 * you ignore whatever that method returns.
		 * Why this is a problem in AVL Trees:
		 * AVL insertions often create a new subtree root after rotations.
		 * If the root changes (e.g., in a rotation at the very top), you’ll never
		 * update root because you threw away the return value.
		 * Effect: Your tree structure might lose nodes or never actually rotate
		 * correctly at the root.
		 */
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
		return rotate(node);
	}

	private Node rotate(Node node) {
		int balance = height(node.left)-height(node.right);
		
		if(balance > 1) {
			int leftBalance = height(node.left.left) - height(node.left.right);
			if(leftBalance > 0) {
				return rotateRight(node);
			}
			if(leftBalance < 0) {
				node.left = rotateLeft(node.left);// changing the left node 
				return rotateRight(node); // changing the parent node 
			}
		}
		if(balance < -1) {
			int rightBalance = height(node.right.left) - height(node.right.right);
			if(rightBalance > 0) {
				node.right = rotateRight(node.right);
				return rotateLeft(node);
			}
			if(rightBalance < 0) {
				return rotateLeft(node); // changing the parent node 
			}
		}
		return node;
	}

	private Node rotateRight(Node p) {
		Node c = p.left;
		Node t = c.right;
		
		c.right = p;
		p.left = t;
		
		p.height = Math.max(height(p.left), height(p.right));
		c.height = Math.max(height(c.left), height(c.right));
		
		return c;
	}

	private Node rotateLeft(Node p) {
		Node c = p.right;
		Node t = c.left;
		
		c.left = p;
		p.right = t;
		
		p.height = Math.max(height(p.left), height(p.right));
		c.height = Math.max(height(c.left), height(c.right));
		
		return c;
	}

	public boolean isBalanced() {
		return isBalanced(root);
	}

	private boolean isBalanced(Node node) {
		if (node == null) {
			return true;
		}
		return Math.abs(height(node.left) - height(node.right)) <= 1 && isBalanced(node.left) && isBalanced(node.right);
	}

	public boolean isEmpty() {
		return root == null;
	}
	
	
}
