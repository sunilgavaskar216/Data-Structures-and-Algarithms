package day_5_arrays.problems;

public class MinimumCosttoMoveChipstoTheSamePosition {
//	1217. Minimum Cost to Move Chips to The Same Position

	public static void main(String[] args) {
		System.out.println(minCostToMoveChips(new int[] {2,2,2,3,3}));
	}

	public static  int minCostToMoveChips(int[] position) {

		int evenCount = 0;
		int oddCount = 0;
		
		for(int i=0;i<position.length;i++) {
			if(position[i]%2 == 0) evenCount++;
			else oddCount++;
		}
		return Math.min(evenCount, oddCount);
	}
}
