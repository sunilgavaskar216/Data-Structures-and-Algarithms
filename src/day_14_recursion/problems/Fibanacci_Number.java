package day_14_recursion.problems;

public class Fibanacci_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(fibanacci(6));
	}

	
	static int fibanacci(int n) {
		
		if(n<=1) return n;
		
		return fibanacci(n-1)+fibanacci(n-2);
	}
}
