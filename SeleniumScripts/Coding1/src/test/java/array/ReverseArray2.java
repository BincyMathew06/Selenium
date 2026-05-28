package array;

import java.util.Arrays;


public class ReverseArray2 {

	public static void main(String[] args) {
		
		int[] a= {2,8,9,0,1,10};
		
		
        int i=0, j=a.length-1,temp;
        
        while (i<j) {
        	
        	temp=a[i];
        	a[i]=a[j];
        	a[j]=temp;
        	
        	i++;
        	j--;
        }
		
		
		System.out.println(Arrays.toString(a));

	}

}

//time and space complexity o(n)