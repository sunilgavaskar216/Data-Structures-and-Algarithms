package day_5_arrays.problems;

public class FindtheHighestAltitude {

	public static void main(String[] args) {
		// 1732. Find the Highest Altitude
//		Input: gain = [-5,1,5,0,-7]
//		Output:1
//		Explanation: The altitudes are [0,-5,-4,1,1,-6]. The highest is 1.
		int arr[]= {-5,1,5,0,-7};
		System.out.println(largestAltitude(arr));
	}

	public static int largestAltitude(int[] gain) {
		int arr[]=new int[gain.length+1];
		arr[0]=0;
		int k=1;
		for(int i=0;i<gain.length;i++) {
			System.out.println(gain[i]+arr[k-1]);
			arr[k] = gain[i]+arr[k-1];
			k++;
		}
		int big = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > big) {
				big = arr[i];
			}
		}
		return big;
	}
}
