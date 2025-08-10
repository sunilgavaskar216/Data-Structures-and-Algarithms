package day_14_recursion.problems;

public class Print_1_to_N {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 10;
		printN(n);
//		print_1_N(n,1);
	}

	static void printN(int n) {

		if (n == 0)
			return;

		System.out.println(n);

//		printN(n - 1);
		printN(--n);
	}

	static void print_1_N(int n,int start) {

		if (start>n )
			return;

		System.out.println(start);

//		print_1_N(n,start+1);
		print_1_N(n,++start);
	}
}
