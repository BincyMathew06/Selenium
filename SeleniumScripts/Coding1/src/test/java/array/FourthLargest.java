package array;

import java.util.Arrays;


public class FourthLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sorting
		
		//int input []= {2,3,4,6,5,9,10,10,10,10};
		 int input[]={1,3,2,4,4,4,4,4,6,7};
				
		findsecondlargest(input);	

	}
	
	
	static void findsecondlargest(int[] input) {
		
		int length=input.length;
		System.out.println(length);
		
		
		if(length<4) {
			
			System.out.println("No fourth largest number");
			
		}
		
		else {
			
			Arrays.sort(input);
			
			for(int i=length-1;i>=0;i--) {
				
				System.out.println(i);
				System.out.println("a[i]"+input[i]);
				
				if(input[i-1]!=input[i] && input[i-1]!=input[i-2] && input[i-2]!=input[i-3] ) {
					
					System.out.println(i);
					System.out.println("Fourth Largest Number is "+input[i-3]);
					
					break;
				}
			}
		}
	
		

		
		
	}
	
	
}

