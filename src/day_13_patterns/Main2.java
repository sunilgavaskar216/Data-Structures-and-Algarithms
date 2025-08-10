package day_13_patterns;

//* 
//* * 
//* * * 
//* * * * 
//* * * * * 
//* * * * 
//* * * 
//* * 
//* 
public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern1_2(5);
	}

	public static void pattern1_2(int n) {
		for (int i = 1; i <= 2 * n - 1; i++) {
			int totalColumns = i <= n ? i : 2 * n - i;
			for (int j = 1; j <= totalColumns; j++) {
				System.err.print("* ");
			}
			System.err.println();
		}
	}

	public static void pattern1_1(int n) {
		int prod = 1;
		for (int i = 1; i <= 2 * n - 1; i++) {
			for (int j = 1; j <= prod; j++) {
				System.err.print("* ");
			}
			if (i < n) {
				prod++;
			} else {
				prod--;
			}
			System.err.println();
		}
	}

	public static void pattern1(int n) {
		int prod = 1;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= prod; j++) {
				System.err.print("* ");
			}
			if (i > (n / 2)) {
				prod--;
			} else {
				prod++;
			}
			System.err.println();
		}
	}
}
