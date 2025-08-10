package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSetDupplicate {

	public static void main(String[] args) {

		List<List<Integer>> list = dupplicateSubSet(new int[] { 1, 2, 2 });

		for (List<Integer> num : list) {
			System.out.println(num);
		}
	}

	static List<List<Integer>> dupplicateSubSet(int[] arr) {
		// sort to handle duplicate 
		Arrays.sort(arr);
		
		List<List<Integer>> outer = new ArrayList<>();
		outer.add(new ArrayList<>());
		int start = 0;
		int end = 0;
		for (int i=0;i<arr.length;i++) {
			start = 0;
			
			if(i>0 && arr[i]==arr[i-1]) {
				start = end+1;//last index+1
			}
			end = outer.size()-1;
			int n = outer.size();
			for (int j = start; j < n; j++) {

				List<Integer> inner = new ArrayList<>(outer.get(j));
				inner.add(arr[i]);
				outer.add(inner);

			}
		}
		return outer;
	}
}
