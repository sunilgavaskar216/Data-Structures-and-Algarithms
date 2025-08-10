package day_3;

public class Prime {

	public static boolean isPrime(long n) {
		if(n==1 || n==2 || n==3) return true;
		int c= 2;
		while(c<=Math.sqrt(n)) {
			if(n%c==0) return false;
			c++;
		}
		return true;
	}
	public static void main(String[] args) {
		long startTime = System.nanoTime();
		System.out.println(isPrime(234567865));
//		for(int i=1;i<=37;i++) {
//			System.out.println(i+" ==> "+isPrime(i));
//		}
		long endTime = System.nanoTime();
		
		System.err.println("Total time taken to complte the task is "+(endTime - startTime));

	}

}
