package array;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {10,8,6,2,4,6,0};
		
		//outer loop to traverse through the element
		for(int i=0; i<a.length-1;i++){
			
			//inner loop for pairwise comparison
			
			for(int j=0;j<a.length-1;j++) {
				
				if(a[j]>a[j+1]) {
					
					
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
					
			}
			
			
		}
		
		System.out.println("Sorted Array"+ Arrays.toString(a));

	}

}
