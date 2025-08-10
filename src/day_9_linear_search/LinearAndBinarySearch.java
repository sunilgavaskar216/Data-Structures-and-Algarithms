package day_9_linear_search;

public class LinearAndBinarySearch {
	public static void main(String[] args) {
//		int[] arr= {1 ,4 ,6, 12 ,34, 45, 50, 66};
//		System.out.println(binarySearchNumber(arr,45));
//		System.err.println(linearSearchNumber(arr,45));
		
		String name="abcde";
		System.out.println(binarySearchCharacter(name.toCharArray(),'b'));
		System.err.println(linearSearchCharacter(name.toCharArray(),'b'));
	}
	
	private static boolean binarySearchCharacter(char[] chars,char c) {
		if(chars.length==0) return false;
		
		int left=0,right=chars.length-1;
		
		while(left<=right) {
			int mid=(left+right)/2;
			if(chars[mid]==c) return true;
			if(chars[mid]<c) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
		return false;
	}

	private static boolean linearSearchCharacter(char[] chars, char c) {
		for(int i=0;i<chars.length;i++) {
			if(chars[i]==c) {
				return true;
			}
		}
		return false;
	}

	static int binarySearchNumber(int[] arr,int target) {
		if(arr.length==0) return -1;
		int left=0,right=arr.length-1;
		
		while(left<=right) {
			int mid=left+right;//1 4 6 12 34 45 50 66
//								 0 1 2 3   4  5  6  7
			if(arr[mid]==target) return mid;
			if(arr[mid]<target) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
//		return Integer.MAX_VALUE;
		return 0;
	}
	
	static int linearSearchNumber(int[] arr,int target) {
		if(arr.length==0) return -1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) return i;
		}
		return -1;
	}

}
