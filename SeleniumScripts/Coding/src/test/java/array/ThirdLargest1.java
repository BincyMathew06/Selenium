package array;

import java.util.Arrays;


public class ThirdLargest1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sorting
		
		int input []= {2,3,4,5,9,10,10,10,10};
				
		findsecondlargest(input);	

	}
	
	
	static void findsecondlargest(int[] input) {
		
		int length=input.length;
		System.out.println(length);
		
		
		if(length<2) {
			
			System.out.println("No second largest number");
			
		}
		
		else {
			
			Arrays.sort(input);
			
			for(int i=length-1;i>=0;i--) {
				
				System.out.println(i);
				System.out.println("a[i]"+input[i]);
				
				if(input[i-1]!=input[i] && input[i-1]!=input[i-2]) {
					
					System.out.println(i);
					System.out.println("Second Largest Number is "+input[i-2]);
					
					break;
				}
			}
		}
	
		

		
		
	}
	
	
}

