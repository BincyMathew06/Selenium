package array;

import java.util.Arrays;

public class DuplicateElements3 {
	
	//not working
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// remove duplicate from sorted array
		
	int[] a= {10,9,6,3,3,3,6,9,9,9,9};
	
	boolean found = false;
	

		
	for(int i=0; i<a.length;i++) {
		
		for(int j=i+1; j<a.length;j++) {

			
			if(a[i]==a[j]) {
				
				
				 System.out.print(a[i] + " ");
                 found = true;
                 break; 
		
			}	
			}
	
	
		}
	
	 if (!found) {
         System.out.println("No duplicates found");
     }

	}

}
