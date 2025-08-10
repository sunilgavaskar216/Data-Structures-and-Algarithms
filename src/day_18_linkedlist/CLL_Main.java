package day_18_linkedlist;

public class CLL_Main {

	
	public static void main(String[] args) {
		CLL cll = new CLL();
		cll.display();
		cll.addFirst(11); // and addLast are same
		cll.addFirst(12);
		cll.addFirst(13);
		cll.display(); 
		cll.delete(12);
		cll.display(); 
		cll.delete(13);
		cll.display(); 
	}
}
