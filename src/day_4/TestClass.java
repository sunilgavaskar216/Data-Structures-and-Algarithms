package day_4;
import java.lang.Class;

class Student {
//	String name;
	 public String getName() {
		 return null;
	 }
	 public int getMarks() {
		 return 10;
	 }
}
public class TestClass {

	public static void main(String[] args) throws ClassNotFoundException {
		Student s1 = new Student();
//		s1.name="Sunil";
//		Class c1 = s1.getClass();
//		
		Student s2 = new Student();
//		Class c2 = s2.getClass();
//		
//		System.out.println(c1.hashCode());
//		System.out.println(c2.hashCode());
//		System.err.println(c1==c2);
		Class a1 = Class.forName("day_4.Student");
		Class a2 = Class.forName("day_4.Student");
		System.out.println(a2.hashCode());
		System.out.println(a2.hashCode());
		System.out.println(a1==a2);
		
		System.err.println(s1.hashCode());
		System.err.println(s2.hashCode());
		
	}

}
