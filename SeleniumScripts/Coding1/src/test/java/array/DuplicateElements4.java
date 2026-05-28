package array;

import java.util.Arrays;

public class DuplicateElements4 {
	
	//not working
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// remove duplicate from sorted array
		
	int[] a= {10,9,6,3,3,3,6,9,9,9,9};
	
	boolean duplicateFound = false;
	

		
	for(int i=0; i<a.length-1;i++) {

			if(a[i]==a[i+1]) {
				
				
				 System.out.print(a[i] + " ");
				 duplicateFound = true;
                
             	 while(i<a.length-1&& a[i]==a[i+1]) {
					
					i++;
					
				}
		
			}	
			}

	
	 if (!duplicateFound) {
         System.out.println("No duplicates found");
     }

	}

}
