package day_14_recursion.problems;

public class NumberofStepstoReduceaNumbertoZero {
//	1342. Number of Steps to Reduce a Number to Zero

	public static void main(String[] args) {

		System.out.println(numberOfSteps(41));
	}

	public static int numberOfSteps(int num) {

		return count(num, 0);
	}

	static int count(int num, int count) {

		if (num == 0)
			return count;
		if ((num & 1) == 0) {
			num = num >> 1; // divides by 2
		} else {
			num--;
		}
		// if(num%2 == 0){
		// num=num/2;
		// }else{
		// num=num-1;
		// }

		return count(num, ++count);
	}
}
