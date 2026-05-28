package array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseArrayInbuilt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Integer a[]= {5,7,8,10};
		
		  Collections.reverse(Arrays.asList(a)); 
		
		
		System.out.println(Arrays.toString(a));
		
		
		Integer arr[] = { 10, 20, 30, 40, 50 }; 
		  
        // Print elements of array 
        System.out.println("Original Array : "
                           + Arrays.toString(arr)); 
  
        // Reversing elements of array using reverse() 
        // method of Arrays class and fetching as 
        // list via asList() 
        Collections.reverse(Arrays.asList(arr)); 
  
        // Print and display reverse updated array 
        System.out.println("Modified Array : "
                           + Arrays.toString(arr)); 

	}

}