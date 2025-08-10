package day_14_recursion.array.problems;

import java.util.ArrayList;
import java.util.Arrays;

public class LinearSearchOnMultipleAccurences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr= {1,2,3,4,5,6,4,9,7,8,1};int target=4;
//		int[] arr= {1,1}; int target=1;
		System.out.println(Arrays.toString(findAllIndex(arr, 0, -1, -1, target)));
		System.err.println(returnList(arr,0,target,new ArrayList<>()));
	}

	
	static int[] findAllIndex(int[] arr,int index,int first,int last,int target) {
		
		if(index == arr.length) return new int[] {first,last};
		if(arr[index] == target) {
			if(first==-1) {
				first=index;
			}else {
				last=index;
			}
			
		}
		return findAllIndex(arr, ++index, first, last, target);
	}
	
	static ArrayList<Integer> returnList(int[] arr,int index,int target,ArrayList<Integer> list){
		
		if(index == arr.length)  return list;
		if(arr[index] == target) {
			list.add(index);
			System.out.println(list.size());
		}
		
		return returnList(arr, ++index, target, list);
		
	}
}
