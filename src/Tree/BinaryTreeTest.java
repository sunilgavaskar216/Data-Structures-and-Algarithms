package Tree;

public class BinaryTreeTest {
	public static void main(String[] arhs) {
		BinaryTree bt=new BinaryTree();
//		8,7,12,15,2,5 
		bt.insert(8);
		bt.insert(7);
		bt.insert(12);
		bt.insert(15);
		bt.insert(2);
		bt.insert(5);
		bt.inOrder();
		bt.preOrder();
		bt.postOrder();
	}
}
