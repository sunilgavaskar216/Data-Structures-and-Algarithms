package day_18_linkedlist;


public class DLLMain {

	public static void main(String[] args) {
//		DLL dl=new DLL();
		DLL_2 dl=new DLL_2();
		dl.addAfter(70, 120);
		dl.addFirst(10);
		dl.addAfter(10, 127);
		dl.display();
		dl.addFirst(20);
		dl.addLast(70);
		dl.display();
		dl.addAt(100, 2); //2 index value
		dl.display();
//		System.out.println(dl.size);
//		dl.displayReverse();
//		dl.display();
//		System.out.println(dl.removeFirst());
//		System.out.println(dl.removeLast());
		dl.addAfter(70, 120);
		dl.addAfter(10, 122);
		dl.display();
//		System.out.println(dl.size);
//		dl.addAt(1000, 2); 
//		dl.display();
//		System.out.println(dl.size);
	}
}
