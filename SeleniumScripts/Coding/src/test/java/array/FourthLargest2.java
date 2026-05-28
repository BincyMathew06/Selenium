package array;

import java.util.Arrays;


public class FourthLargest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sorting
		
		int input []= {2,3,4,6,5,9,10,10,10,10};
				
		findsecondlargest(input);	

	}
	
	
	static void findsecondlargest(int[] input) {
		
		int length=input.length;
	
		if(length<4) {
			
			System.out.println("No fourth largest number");
			
		}
		
		else {
			
			Arrays.sort(input);
			
			for(int i=length-1;i>=0;i--) {
				
				if(input[i-1]!=input[i] && input[i-1]!=input[i-2] && input[i-2]!=input[i-3] ) {
					
					System.out.println("Fourth Largest Number is "+input[i-3]);
					
					break;
				}
			}
		}
	
		

		
		
	}
	
	
}

