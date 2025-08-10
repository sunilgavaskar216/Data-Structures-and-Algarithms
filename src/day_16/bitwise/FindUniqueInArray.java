package day_16.bitwise;

public class FindUniqueInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,3,4,1,2,3,4,1,6};
		System.err.println(uniqueElement(arr));;
	}

	public static int uniqueElement(int[] arr) {
		int unique=0;
		
		for(int n:arr) {
			System.out.println(unique^n);
			unique=unique^n;
		}
		return unique;
	}
}
