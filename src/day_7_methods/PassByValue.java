package day_7_methods;

public class PassByValue {

	public static void main(String[] args) {
		int a = 10;
		changeA(a);
		System.out.println(a);

		Integer b = 20;
		changeB(b);
		System.err.println(b);// the answer is 20
		/*
		 * because:
		 * In Java, even for objects like Integer, the method receives a copy of the
		 * reference.
		 * When you do x = 30;, you are actually doing autoboxing: it becomes x =
		 * Integer.valueOf(20);.
		 * This just changes the copy of the reference inside change() to point to a new
		 * Integer object.
		 * The original reference a in main still points to the old Integer(10) object.
		 */

	}

	private static void changeB(Integer b) {
		b = 30;

	}

	private static void changeA(int a) {
		a = 20;

	}

}
