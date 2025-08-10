package day_13_patterns;

public class Main28 {
//    *  
//   * *  
//  * * *  
// * * * *  
//* * * * *  
// * * * *  
//  * * *  
//   * *  
//    *   

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern1(5);
	}

	// problem no 28
	public static void pattern1(int n) {
		
		for(int i=1;i<=2*n-1;i++) {
			int totalColumns = i <= n ? i : 2 * n - i;
			int totalSpaces = n - totalColumns;
			for(int j=1;j<=totalSpaces;j++) {
				System.err.print(" ");
			}
			
			for(int j=1;j<=totalColumns;j++) {
				System.err.print("* ");
			}
			System.err.println(" ");
		}
	}
}
