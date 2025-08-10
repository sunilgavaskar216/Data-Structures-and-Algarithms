package day_13_patterns;

public class Main30 {

	public static void main(String[] args) {
		pattern1(5);	
	}
	public static void pattern1(int n) {
		
		
		for(int i=1;i<=n;i++) {
			
			int totalSpaces=n-i;
			for(int j=1;j<=totalSpaces;j++) {
				System.err.print("  ");
			}
			
			int value=i;
			for(int j=1;j<=2*i-1;j++) {
				System.err.print(value+" ");
				if(j<i) {
					value--;
				}else {
					value++;
				}
			}
			System.err.println();
		}
	}
}
