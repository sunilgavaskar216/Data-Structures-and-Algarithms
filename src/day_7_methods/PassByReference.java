package day_7_methods;
class Student{
	String name;

	public Student(String name) {
		super();
		this.name = name;
	}
	public void setName(String name) {
		this.name=name;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + "]";
	}
	
}
public class PassByReference {

	public static void main(String[] args) {
		Student s1=new Student("Sunil");
		changeName1(s1);
		System.out.println(s1);
		
		Student s2=new Student("Viay");
		changeName2(s2);
		System.err.println(s2);

	}

	private static void changeName1(Student s) {
		s.setName("gavaskar");
		
	}
	private static void changeName2(Student s) {
		s=new Student("Kumar");
		
	}

}
