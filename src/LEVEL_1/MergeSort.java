package LEVEL_1;

import java.util.Arrays;

public class MergeSort {

	static void mergeSort(int[] arr,int l,int r) {
		if(l<r) {
			System.err.println("l:->"+l+" r->"+r);
			int mid=(l+r)/2;
			mergeSort(arr,l,mid);
			mergeSort(arr,mid+1,r);
			merge(arr,l,mid,r);
		}
	}
	private static void merge(int[] arr, int l, int mid, int r) {
//		System.err.println("l:->"+l+" r->"+r);
		int n1=mid-l+1;
		int n2=r-mid;
		int[] lArray=new int[n1];
		int[] rArray=new int[n2];
		for(int x=0;x<n1;x++) {
			lArray[x]=arr[l+x];
		}
		for(int x=0;x<n2;x++) {
			rArray[x]=arr[mid+1+x];
		}
		int i=0,j=0,k=l;
		while(i<n1&& j<n2) {
			if(lArray[i]<=rArray[j]) {
				arr[k]=lArray[i];
				i++;
			}else {
				arr[k]=rArray[j];
				j++;
			}
			k++;
		}
		while(i<n1) {
			arr[k]=lArray[i];
			i++;
			k++;
		}
		while(j<n2) {
			arr[k]=rArray[j];
			j++;
			k++;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {4,1,3,5};
		mergeSort(arr, 0, arr.length-1);
		Arrays.stream(arr).forEach(ele->System.out.print(ele+" "));
	}

}
