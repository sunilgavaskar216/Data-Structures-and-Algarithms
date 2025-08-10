package day_14_recursion;

public class Mian {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		message(1);
	}

	public static void message(int num) {
		System.err.println("Hello world");
		if(num==5) {
			return;
		}
		message(num+1);
	}
}
