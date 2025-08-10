package day_14_recursion.problems;

public class Count_Number_of_Zeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(countZeros(12040000, 0));
	}

	
	static int countZeros(int num,int count) {
		
		if(num == 0) return count;
		
		if(num%10 == 0) {
			count++;
		}
		
		return countZeros(num/10, count);
	}
}
