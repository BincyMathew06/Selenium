package array;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String arr[]= {"Dog","Cat","Elephant"};
		
		
		ArrayList al=new ArrayList(Arrays.asList(arr));
		
		System.out.println(al);
		
		
		  Integer a[]= {2,1};
	      
	      ArrayList<Integer> al1=new ArrayList<Integer>(Arrays.asList(a));
			System.out.println(al1);

	}

}
