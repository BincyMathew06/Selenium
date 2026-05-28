package array;

import java.util.Arrays;

public class KthSmallestEasy {
	
	
	private static int findKthsmallest(int[] a, int k) {
		
		
		Arrays.sort(a);
		return a[k-1];
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= { 1,2,3,4,5,6,7};
		
		int k=6;
		
		System.out.println(findKthsmallest(a ,k));

	}

	

}
