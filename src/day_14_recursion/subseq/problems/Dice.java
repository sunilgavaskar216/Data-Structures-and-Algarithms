package day_14_recursion.subseq.problems;

public class Dice {

	public static void main(String[] args) {
//		dice("", 4);
		diceFace("", 4,9);
	}

	static void dice(String p, int target) {
		if (target == 0) {
			System.out.println(p);
			return;
		}
		for (int i = 1; i <= 6 && i <= target; i++) {
			dice(p + i, target - i);
		}
	}
	
	static void diceFace(String p, int target,int face) {
		if (target == 0) {
			System.out.println(p);
			return;
		}
		for (int i = 1; i <= face && i <= target; i++) {
			diceFace(p + i, target - i,face);
		}
	}
}
