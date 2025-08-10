package day_7_methods;

public class ArmStrongNumber_3 {

	public static void main(String[] args) {
		for(int i=100;i<=1000;i++) {
			if(isAmrmStrong(i)) {
				System.err.println(i+" is Armstrong");
			}
		}

	}

	private static boolean isAmrmStrong(int i) {
		int temp=i,sum=0;
		
		while(i!=0) {
			int rem=i%10;
			sum=sum+(int)Math.pow(rem,3);
			i=i/10;
		}
		return temp==sum;
	}

}
