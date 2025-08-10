package day_5_arrays.problems.medium;

import java.util.Arrays;

public class Product_of_Array_Except {
//	238. Product of Array Except Self
	
	
	public static void main(String[] args) {
		int arr[]= {-1,1,0,-3,3};
		System.out.println(Arrays.toString(productExceptSelf(arr)));
	}
	
	public static  int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] arr=new int[n];
        int prod=1;
        int zeroCount=0;
        for(int i=0;i<n;i++) {
        	if(nums[i] !=0) {
        		prod=prod*nums[i];
        	}else {
        		zeroCount++;
        	}
        }
        for(int i=0;i<n;i++) {
        	if(nums[i] !=0 && zeroCount==0) {
        		arr[i] = prod/nums[i];
        	}else if(nums[i]==0 && zeroCount==1){
        		arr[i] = prod; //when zerosCount is 2 then all elements will be zero
        	}else {
        		arr[i] = 0;
        	}
        }
        return arr;
    }
	
	public static  int[] productExceptSelf_1(int[] nums) {
        int n = nums.length;
        int[] arr=new int[n];

        for(int i=0;i<nums.length;i++){
            int count = 1;
            for(int j=0;j<n;j++){
                if(i!=j){
                	count=count*nums[j];
                }
            }
            arr[i]=count;
        }

        return arr;
    }
}

