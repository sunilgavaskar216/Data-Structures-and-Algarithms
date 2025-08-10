package day_20_trees;

import java.util.Scanner;

public class CustomBinaryTree {
	class Node {

		int value;
		Node left;
		Node right;

		public Node(int value) {
			this.value = value;
		}

	}

	private Node root;

	public CustomBinaryTree() {}

	public void populate(Scanner scanner) {
		System.out.println("Enter the root Node: ");
		int value = scanner.nextInt();
		root = new Node(value);
		populate(scanner, root);
	}

	private void populate(Scanner scanner, Node root) {
		System.out.println("Do you want to insert left node for " + root.value);
		boolean isLeft = scanner.nextBoolean();
		if (isLeft) {
			System.out.println("Enter the left value: ");
			int value = scanner.nextInt();
			root.left = new Node(value);
			populate(scanner, root.left);
		}

		System.out.println("Do you want to insert right node for " + root.value);
		boolean isRight = scanner.nextBoolean();
		if (isRight) {
			System.out.println("Enter the right value: ");
			int value = scanner.nextInt();
			root.right = new Node(value);
			populate(scanner, root.right);
		}
	}

	public void display() {
		display(root, "");
	}

	private void display(Node root, String indent) {

		if (root == null) {
			return;
		}
		System.out.println(indent + root.value);
		display(root.left, indent + "\t");
		display(root.right, indent + "\t");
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

/*
 * 
 * | |---->9 15 | | |---->14 | |---->6 | | | |---->10 | | |---->8
 */
