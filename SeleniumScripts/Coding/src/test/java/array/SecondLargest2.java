package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SecondLargest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sorting
		
		List<Integer> input= Arrays.asList(2,3,4,5,9,10,10);
				
		System.out.println("Second Largest number is "+findsecondlargest(input));	

	}
	
	
	static int findsecondlargest(List<Integer> input) {
		
		int firstmax=Integer.MIN_VALUE;
		
		int secondmax=Integer.MIN_VALUE;
		
		for(int num:input) {
			
			if(num>firstmax) {
				
				secondmax=firstmax;
				firstmax=num;
				
			}
			
			else if(num>secondmax && num!=firstmax) {
				
				secondmax=num;
			}
		}
		
		
		return secondmax;
	}

}
