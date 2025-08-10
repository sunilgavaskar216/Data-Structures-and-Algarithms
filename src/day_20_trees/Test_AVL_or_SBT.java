package day_20_trees;

public class Test_AVL_or_SBT {

	public static void main(String[] args) {
		AVL_or_SBT avl = new AVL_or_SBT();
		
		for(int i=0;i<1000;i++) {
			avl.insert(i);
		}
		System.out.println(avl.rootHeight());
//		avl.display();
		
	}
}
