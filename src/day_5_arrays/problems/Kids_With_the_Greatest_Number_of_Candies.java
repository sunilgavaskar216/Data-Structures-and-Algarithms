package day_5_arrays.problems;

import java.util.ArrayList;
import java.util.List;

public class Kids_With_the_Greatest_Number_of_Candies {
//	1431. Kids With the Greatest Number of Candies
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] candies = {2,3,5,1,3}; 
		int extraCandies = 3;
		System.out.println(kidsWithCandies(candies,extraCandies));
		
	}

	public static  List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
		List<Boolean> list = new ArrayList<>();
		int big=candies[0];
		
		for(int i=1;i<candies.length;i++) {
			if(candies[i]>big) {
				big=candies[i];
			}
		}
		for(int i=0;i<candies.length;i++) {
			if(candies[i]+extraCandies>=big) {
				list.add(true);
			}else {
				list.add(false);
			}
		}
		return list;
	}
}
/*
 * 
 * Input: candies = [2,3,5,1,3], extraCandies = 3 Output:
 * [true,true,true,false,true] Explanation: The current max value is 5 which is
 * held by Kid 3
 * 
 * Kid 1, they will have 2 + 3 = 5 candies, which is greater or equal to the
 * current max of 5. Kid 2, they will have 3 + 3 = 6 candies, which is greater
 * or equal to the current max of 5. Kid 3, they will have 5 + 3 = 8 candies,
 * which is greater or equal to the current max of 5. Kid 4, they will have 1 +
 * 3 = 4 candies, which is less than the current max of 5. Kid 5, they will have
 * 3 + 3 = 6 candies, which is greater or equal to the current max of 5.
 * 
 * I hope this explains it better
 */