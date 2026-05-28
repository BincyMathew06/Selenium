package test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Test123 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {7,7,7
				
		
		
		
		
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		};
		
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		
		for(int num:a) {
			
			if(num>largest) {
				
				secondLargest=largest;
				largest=num;
				
				
				
			}
			
			else if(num>secondLargest && num!=largest) {
				
				secondLargest=num;
			}
		}
 
		
		if(secondLargest==Integer.MIN_VALUE) {
			
			System.out.println("no secondlargest");
		}
		else {
			
			System.out.println(secondLargest);
		}
		
	}

}
