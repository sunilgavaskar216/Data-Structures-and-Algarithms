package day_16.bitwise;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		decToBin(43);
//		decToOct(9);
//		binToDec(11111110);
		
		byte a=(byte)128;
		byte b=(byte)~a;
		byte c=(byte)(b+1);
		System.out.println((byte)c);
		System.err.println(Integer.toBinaryString(c));
	}
	
	public static void binToDec(int n) {
		/*1011
		 *1*2pow(3) + 0*2pow(2) + 1*2pow(1) + 1*2pow(0)
		 */
		int mul=0,sum=0;
		while(n!=0) {
			int rem=n%10;
			 sum=(int) (sum+rem*Math.pow(2, mul));
			 mul++;
			 n=n/10;
		}
		System.out.println((byte)sum);
	}
	public static void decToBin(int n) {
		String bin="";
		while(n!=0) {
			int rem=n%2;
			bin=rem+bin;
			n=n/2;
		}
		System.out.println(bin);
	}
	public static void decToOct(int n) {
//		System.out.println(Integer.toOctalString(n));;
		String bin="";
		while(n!=0) {
			int rem=n%8;
			bin=rem+bin;
			n=n/8;
		}
		System.out.println(bin);
	}
}
