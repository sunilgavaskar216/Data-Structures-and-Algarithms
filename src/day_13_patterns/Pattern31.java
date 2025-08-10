package day_13_patterns;

public class Pattern31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern31_1(4);
	}
	public static void pattern31_1(int num) {

		int n = 2 * num;
		for (int i = 0; i <= n; i++) {

			for (int j = 0; j <= n; j++) {
				int min = Math.min(Math.min(i, j), Math.min(n - i, n - j));

				System.out.print(min + "  ");

			}
			System.out.println();
//			0  0  0  0  0  0  0  0  0  
//			0  1  1  1  1  1  1  1  0  
//			0  1  2  2  2  2  2  1  0  
//			0  1  2  3  3  3  2  1  0  
//			0  1  2  3  4  3  2  1  0  
//			0  1  2  3  3  3  2  1  0  
//			0  1  2  2  2  2  2  1  0  
//			0  1  1  1  1  1  1  1  0  
//			0  0  0  0  0  0  0  0  0  
		
		}
	}
	public static void pattern31_2(int num) {
		int n = 2 * num-1;
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= n; j++) {
				int left = j - 1;
				int right = n - j;
				int top = i - 1;
				int bottom = n - i;
				int min = num - Math.min(Math.min(top, bottom), Math.min(left, right));

				System.out.print(min + "  ");

			}
			System.out.println();
//			4  4  4  4  4  4  4  
//			4  3  3  3  3  3  4  
//			4  3  2  2  2  3  4  
//			4  3  2  1  2  3  4  
//			4  3  2  2  2  3  4  
//			4  3  3  3  3  3  4  
//			4  4  4  4  4  4  4  
		}
	}
	public static void pattern31_3(int num) {
		int n = 2 * num;
		for (int i = 0; i <= n; i++) {

			for (int j = 0; j <= n; j++) {
				int min = num - Math.min(Math.min(i, j), Math.min(n - i, n - j));

				System.out.print(min + "  ");

			}
			System.out.println();
//			4  4  4  4  4  4  4  4  4  
//			4  3  3  3  3  3  3  3  4  
//			4  3  2  2  2  2  2  3  4  
//			4  3  2  1  1  1  2  3  4  
//			4  3  2  1  0  1  2  3  4  
//			4  3  2  1  1  1  2  3  4  
//			4  3  2  2  2  2  2  3  4  
//			4  3  3  3  3  3  3  3  4  
//			4  4  4  4  4  4  4  4  4  

		}
	}
	
}
