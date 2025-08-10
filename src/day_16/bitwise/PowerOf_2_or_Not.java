package day_16.bitwise;

public class PowerOf_2_or_Not {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		int n=10;
		powerOf2(n); // if n=0 throw error
		powerOf2_2(n); // if n=0 throw error
	}

	public static void powerOf2(int n) {
		
		if((n&(n-1))==0) {
			System.out.println(n+" is a power of 2");
		}else {
			System.err.println(n+" is not a power of 2");
		}
		/*
		 * n & (n-1) == 0 power of 2
		 * ex:
		 * n=8 1000 n-1(7) =0111
		 * 1000
		 * 0111
		 * ==0 
		 * 
		 * n=9 n-18
		 * 1001
		 * 1000 
		 * !=0
		 * 
		 * 
		 */
	}
	public static void powerOf2_2(int n) {
		int temp=n;
		int count = 0;
		while (n > 0) {
			int last = n & 1;
			if (last == 1) {
				count++;
			}
			n=n>>1;
		}
		if(count==1) {
			System.out.println(temp+" is a power of 2");
		}else {
			System.err.println(temp+" is not a power of 2");
		}
		
////		int num=Integer.parseInt(Integer.toBinaryString(n));
//		int digCount = (int)((Math.log(n)/(Math.log(2)))+1);
//		System.err.println(n&(1<<digCount-1));
//		int results = n&(1<<digCount-1);
//		System.out.println(results!=0?true:false);
	}
}
