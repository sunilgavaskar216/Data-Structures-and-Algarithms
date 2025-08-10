package day_10_binary_search.problems;

public class SmallestLetterGreaterThanTarget {

	public static void main(String[] args) {
		char[] arr = { 'c', 'f', 'j' };
		System.out.println(nextGreatestLetter(arr, 'c'));
	}

	public static char nextGreatestLetter(char[] letters, char target) {

	       
		int start=0,end=letters.length-1;

        while(start<=end){
            int mid = start+(end-start)/2;

            if(letters[mid]<=target){
                start=mid+1;
            }else{
                end=mid-1;
            }
            
//            if(target<letters[mid]){
//                end=mid-1;
//            }else{
//                start=mid+1;
//            }
        }

        return letters[start % letters.length];
//        % letters.length "The array wraps around."
     // That means if target is bigger than or equal to all elements, the smallest letter 
//        greater than target is the first element in the array.
    }

}
