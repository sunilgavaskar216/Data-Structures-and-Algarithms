package day_5_arrays.problems;

import java.util.ArrayList;
import java.util.List;

public class LuckyNumbersinaMatrix {
//	1380. Lucky Numbers in a Matrix
	/*
	 * Input: matrix = [[3,7,8],[9,11,13],[15,16,17]] 
	 * Output: [15] 
	 * Explanation: 15 is the only lucky number since it is the minimum in its row and the maximum
	 * in its column.
	 */

	public static void main(String[] args) {
		int arr[][]= {{3,8,7},{9,13,11},{15,16,17}};
//		System.out.println(luckyNumbers(arr));
		System.out.println(luckyNumbers2(arr));
	}

	public static List<Integer> luckyNumbers(int[][] matrix) {

		List<Integer> list = new ArrayList<>();

		int m=matrix.length;
		int n=matrix[0].length;
		
		for(int i=0;i<m;i++) {
			
//			find the minimum in the row
			int minValue=matrix[i][0];// assume first index of each row is minValue
			int colIndex=0; // assume 
			
			for(int j=1;j<n;j++) {
				if(matrix[i][j]<minValue) {
					minValue=matrix[i][j];
					colIndex=j;
				}
			}
			
//			check is that maxValue in that column 
			boolean  isLucky=true;
			for(int k=0;k<m;k++) {
				if(minValue < matrix [k][colIndex]) {
					isLucky=false;
					break;
				}
			}
			 if(isLucky) list.add(minValue);
			
			
			
		}
		
		return list;
	}
	
	static int findMin(int[] x){
        int min = 0;
        for(int i=0;i<x.length;i++){
            if(x[i]<x[min]){
                min = i;
            }
        }
        return min;
    }
    static boolean isBigg(int ind,int ele,int[][] mat){
        for(int[] x:mat){
            if(x[ind]>ele){
                return false;
            }
        }
        return true;
    }
    public static List<Integer> luckyNumbers2(int[][] matrix) {
        List<Integer> ar = new ArrayList<>();
        for(int[] x:matrix){
            int minInd = findMin(x);
            int minEle = x[minInd];
            if(isBigg(minInd,minEle,matrix)){
                ar.add(minEle);
            }
        }
        return ar;
    }
}
