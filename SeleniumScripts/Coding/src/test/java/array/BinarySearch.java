package array;

import java.util.Arrays;

// Only if Array is sorted

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {1,2,3,4,5,6};
		
		System.out.println(BinarySearch1 (arr,3));
		
		
		System.out.println(BinarySearch1 (arr,1));
		
		System.out.println(BinarySearch1 (arr,8));
		
		// print the index
		
		System.out.println(Arrays.binarySearch(arr, 6));


	}

	private static boolean BinarySearch1(int[] arr, int item) {
		// TODO Auto-generated method stub
		
		int min=0;
		
		int max=arr.length-1;
		
		while(min<max) {
			
			int mid= min+max/2;
			
			if(item==arr[mid]) {
				
				return true;
			}else if(item<arr[mid]) {
				
				max=mid-1;
			}
			
			else {
				
				min=mid+1;
			}
		}
		return false;
	}

}
