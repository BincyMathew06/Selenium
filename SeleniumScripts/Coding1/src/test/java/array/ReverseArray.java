package array;

import java.util.Arrays;


public class ReverseArray {

	public static void main(String[] args) {
		
		int[] a= {2,8,9,0,1,10};
		int temp[]=new int[a.length];
		

		
		for(int i=0;i<a.length;i++) {
			
			temp[i]=a[a.length-i-1];
		}
		
		System.out.println(Arrays.toString(temp));

	}

}

//time and space complexity o(n)