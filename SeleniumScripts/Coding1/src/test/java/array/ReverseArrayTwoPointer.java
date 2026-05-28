package array;

import java.util.Arrays;

//time complexity O(n)  Space O(1)

public class ReverseArrayTwoPointer {

	public static void main(String[] args) {
		
		int[] a= {3,6,7,7,8,9,0};
		
		int length=a.length;
		
		int start=0;
		
		int end=length-1;
		
		while(start<end) {
			
			int temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			
			start++;
			
			end--;
			
		}

		
		System.out.println(Arrays.toString(a));
	}

}
