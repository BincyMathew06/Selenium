package array;

import java.util.Arrays;

public class ReverseArraySwap {

	public static void main(String[] args) {
		
		
		int[] a= {4,6,7,2,10,11};
		
		int n=a.length;
		
	    //iterate array over first half;
		
		//swap a[i] with a[n-i-1]
		
		for(int i=0;i<n/2;i++) {
			
			int temp=a[i];
			
			a[i]=a[n-i-1];
			
			a[n-i-1]=temp;
		}
		
		
		System.out.println(Arrays.toString(a));

	}

}
