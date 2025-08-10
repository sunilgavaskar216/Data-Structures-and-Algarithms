package day_20_trees;

public class SegmentTree {
	class Node {
		private int value;
		private Node left;
		private Node right;
		private int start;
		private int end;

		Node(int value) {
			this.value = value;
		}

		Node(int start, int end) {
			this.start = start;
			this.end = end;
		}

		public int getValue() {
			return this.value;
		}
	}

	Node root;

	public SegmentTree() {
	}

	public void constructSegmentTree(int[] arr) {
		this.root = constructSegmentTree(arr, 0, arr.length - 1);
	}

	private Node constructSegmentTree(int[] arr, int start, int end) {
		if (start == end) {
			Node node = new Node(start, end);
			node.value = arr[start];
			return node;
		}
//		every time values will change and ranges also will change if added new ele
		int mid = (start + end) / 2;
		Node node = new Node(start, end);
		node.left = constructSegmentTree(arr, start, mid);
		node.right = constructSegmentTree(arr, mid + 1, end);

		node.value = node.left.value + node.right.value;

		return node;
	}

	public void display() {
		display(root);
	}

	private void display(Node node) {
		String str = "";
//		if(node.left != null) {
//			str=str+"Interval=["+node.left.start+"-"+node.left.end+"] and data: "+node.left.value+" => ";
//		}else {
//			str = str+"No left child";
//		}
		
		str=str+"Interval=["+node.start+"-"+node.end+"] and data: "+node.value;
		
//		if(node.right != null) {
//			str=str+"Interval=["+node.right.start+"-"+node.right.end+"] and data: "+node.right.value+" => ";
//		}else {
//			str = str+"No right child";
//		}
		
		System.out.println(str);
		if(node.left != null) {
			display(node.left);
		}
		if(node.right != null) {
			display(node.right);
		}
	}

	public int query(int start, int end) {

		return query(root, start, end);
	}

	private int query(Node node, int start, int end) {

		if (node.start >= start && node.end <= end) {
			return node.value;
		} else if (node.start > end || node.end < start) {
//			completely out of the range
			return 0;
		} else {
			return query(node.left, start, end) + query(node.right, start, end);
		}

	}

	public void update(int index, int value) {
		updateValue(root, index, value);
	}

	private int updateValue(Node node, int index, int value) {
		if (index >= node.start && index <= node.end) {
			
			if(index == node.start && index == node.end) {
				node.value = value;
				return node.value;
			}else {
				int leftValue = updateValue(node.left, index, value);
				int rightValue = updateValue(node.right, index, value);
				node.value=leftValue+rightValue;
				return node.value;
			}
		}
		return node.value;
	}

	public static void main(String[] args) {
		SegmentTree st = new SegmentTree();
//		int[] arr = new int[] { 3, 4, 9, 12 };
		int[] arr = new int[] { 3,8,6,7,-2,-8,4,9 };
		st.constructSegmentTree(arr);
//		st.display();
		st.update(0, 5);
//		System.out.println(st.query(0, 6));
		st.display();
	}
}
