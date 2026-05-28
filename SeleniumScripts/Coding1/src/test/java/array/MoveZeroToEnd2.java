package array;

import java.util.Arrays;

public class MoveZeroToEnd2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {5,0,9,0,8,0,5,6,7};
		
		int nonzeroindex=0;  // where to place non zero
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]!=0) {
				
				a[nonzeroindex]=a[i];
				
				nonzeroindex++;
				
				}
				
		}
		
for(int i=nonzeroindex;i<a.length;i++) {
			
			a[i]=0;
				
		}
		
		System.out.println(Arrays.toString(a));

	}

}
