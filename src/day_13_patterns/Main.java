package day_13_patterns;

public class Main {
	public static void pattern() {

	}

	public static void main(String[] args) {
		pattern1(5);
		
	}

	public static void pattern3(int n) {
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.err.print(j+" ");
			}
			System.err.println();
		}
	}

	public static void pattern2(int n) {
		
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.err.print("*");
		}
		System.err.println();
	}
//	*
//	**
//	***
//	****
//	*****
	}

	public static void pattern1(int n) {

		for (int i = n; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.err.print("*");
			}
			System.err.println();
		}
		System.out.println();
		for (int i = 1; i <=n; i++) {
			for (int j = 1; j <= n-i+1; j++) {
				System.err.print("*");
			}
			System.err.println();
		}
		System.out.println();
		for (int i = 0; i <n; i++) {
			for (int j = 1; j <= n-i; j++) {
				System.err.print("*");
			}
			System.err.println();
		}
//		*****
//		****
//		***
//		**
//		*
	}
}
