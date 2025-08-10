package day_13_patterns;

public class Main17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern(5);
	}

//        1 
//      2 1 2 
//    3 2 1 2 3 
//  4 3 2 1 2 3 4 
//5 4 3 2 1 2 3 4 5 
//  4 3 2 1 2 3 4 
//    3 2 1 2 3 
//      2 1 2 
//        1 

	public static void pattern(int n) {

		for(int i=1;i<=n*2-1;i++) {
			
			int totalColumns = i<=n ? 2*i-1:  2*(2*n-i)-1;
			int totalSpaces = i<=n ? n-i: i-n;
			
			for(int j=1;j<=totalSpaces;j++) {
				System.out.print("  ");
			}
			int value=(totalColumns+1)/2;
			for(int k=1;k<=totalColumns;k++) {
				System.out.print(value+" ");
				
				if(k<(totalColumns/2)+1) {
					value--;
				}else {
					value++;
				}
			}
			System.out.println();
		}
//		
		
		
//		
//		for (int i = 1; i <= 2 * n - 1; i++) {
//
//			int totalColumns = i <= n ? i : 2 * n - i;
//			int totalSpaces  = n - totalColumns;
//			
//			for (int j = 1; j <= totalSpaces; j++) {
//				System.out.print("  ");
//			}
//			for(int j=totalColumns;j>=1;j--) {
//				System.out.print(j+" ");
//			}
//			for(int k=2;k<=totalColumns;k++) {
//				System.out.print(k+" ");
//			}
//			System.out.println();
//			
//		}
	}

}
