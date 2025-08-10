package day_9_linear_search;

public class EvenNumberDigits {

	public static void main(String[] args) {
		int[] nums= {12,345,2,6,7896,77};
		System.out.println(findNumbers(nums));
	}

	public static int findNumbers(int[] nums) {
		if(nums.length==0) return 0;
		int evenCount=0;
		for(int i=0;i<nums.length;i++) {
			if(even(nums[i])) {
				evenCount++;	
			}
		}
		return evenCount;
	}
	
	public static  boolean even(int n) {
		int count=0;
		while(n!=0) {
			n=n/10;
			count++;
		}
		return count>0 && count%2==0;
		
//		int inbuildCount= (int)Math.log10(n);
//		return inbuildCount>0 && inbuildCount%2==0;
	}
}
