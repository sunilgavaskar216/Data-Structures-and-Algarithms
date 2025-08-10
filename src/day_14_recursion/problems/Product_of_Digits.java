package day_14_recursion.problems;

public class Product_of_Digits {

	public static void main(String[] args) {
		System.err.println(prod_of_Digits(1));
	}

	static int prod_of_Digits(int num) {
		
//		if(num ==0) return 1;
		if(num%10 == num) return num; // when there is only one num then return that num1%10 =1
		
		return num%10 * prod_of_Digits(num/10);
	}
}
