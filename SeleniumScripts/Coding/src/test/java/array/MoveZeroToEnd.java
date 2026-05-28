package array;

import java.util.Arrays;

public class MoveZeroToEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {5,0,0,9,0,8,0,5,6,7};
		
		
		int nonzeroindex=0;  // where to place non zero
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]!=0) {
				
				
				if(nonzeroindex!=i) {
				
				int temp=a[nonzeroindex];
				
				a[nonzeroindex]=a[i];
				
				a[i]=temp;
				
				}
				
				nonzeroindex++;
		
			
			}
		}
		
		System.out.println(Arrays.toString(a));

	}

}
