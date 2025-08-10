package day_14_recursion.subseq;

import java.util.ArrayList;
import java.util.List;

public class IterativeProgramToPrintSbSequence {

	public static void main(String[] args) {

		List<List<Integer>> list = subSet(new int[] {1,2,3});
		
		for(List<Integer> num : list) {
			System.out.println(num);
		}
	}

	static List<List<Integer>> subSet(int[] arr){
//		Goal: Return all possible subsets of the given array arr
		List<List<Integer>> outer = new ArrayList<>();
		outer.add(new ArrayList<>());
		
		for(int num:arr) {
			int n = outer.size();
			
			for(int i=0;i<n;i++) {
				List<Integer> inner = new ArrayList<>(outer.get(i)); // creating the copy of array
				inner.add(num);
				outer.add(inner);
			}
			
			
		}
		
		
		return outer;
		
	}
	
/*	static List<List<Integer>> subSet(int[] arr)
	Goal: Return all possible subsets of the given array arr.

	Return type: A list of lists, where each list is a subset of the input.

	🔍 Step 1: Initialize the outer list
	
	List<List<Integer>> outer = new ArrayList<>();
	outer.add(new ArrayList<>());
	outer will eventually contain all subsets.

	We start with one subset: the empty set [].

	So we initialize outer with just one element: [].

	Example:
	If arr = [1, 2, 3],
	Initially, outer = [ [] ]

	🔁 Step 2: Iterate over each number in input array

	for(int num : arr) {
	We go through each number in the array and build new subsets by adding this number to all existing subsets.

	⚙️ Step 3: Work with current size of outer list
	
	int n = outer.size();
	At each step, outer contains the subsets so far.

	We store the current size because we will be adding new subsets inside the loop.

	💡 Step 4: Create new subsets including the current number
	
	for(int i = 0; i < n; i++) {
	    List<Integer> inner = new ArrayList<>(outer.get(i));
	    inner.add(num);
	    outer.add(inner);
	}
	For each existing subset in outer, we:

	Create a copy of it (so we don’t modify the original).

	Add the current number num to the copy.

	Add this new subset back to outer.
	*/
}
