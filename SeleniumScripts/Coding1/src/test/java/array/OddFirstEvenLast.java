package array;

import java.util.ArrayList;
import java.util.Arrays;

public class OddFirstEvenLast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int a[]= {1,2,3,4,5,6,7};
	int a[]= {1,2,3,4,5,6,7,8,9};
		
		
	int oddindex=0;  // where to place non zero
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]%2!=0) {
				
				if(oddindex!=i) {
					
				int temp=a[oddindex];
				
				a[oddindex]=a[i];
				
				a[i]=temp;
				
				}
				
				oddindex++;
			
			}
				
		}
		
		System.out.println(Arrays.toString(a));

	}


	}


