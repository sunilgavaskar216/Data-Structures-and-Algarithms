package day_14_recursion.problems;

public class Sum_of_Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(sunOf_Digits(1234567891));
	}

	static int sunOf_Digits(int num) {
		
		if(num == 0) return 0;
		
		return num%10 +sunOf_Digits(num/10);
	}
}
