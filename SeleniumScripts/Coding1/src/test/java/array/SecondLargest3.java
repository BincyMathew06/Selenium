package array;

import java.util.Arrays;


public class SecondLargest3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sorting
		
		int input []= {2,3,4,5,9,10,10,10,10,10};
				
		findsecondlargest(input);	

	}
	
	
	static void findsecondlargest(int[] input) {
		
		int length=input.length;
		
		
		if(length<2) {
			
			System.out.println("No second largest number");
			
		}
		
		else {
			
			Arrays.sort(input);
			
			for(int i=length-2;i>=0;i--) {
				
				
				if(input[length-1]!=input[i]) {
					
					
					System.out.println("Second Largest Number is "+input[i]);
					
					break;
				}
			}
		}
	
		

		
		
	}
	
	
}

