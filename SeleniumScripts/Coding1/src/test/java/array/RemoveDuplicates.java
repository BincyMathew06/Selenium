package array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		
		int a[]= {4,8,0,7,6,1,1,5,6,4,4};

		Set<Integer> set=new HashSet<Integer>();
		
		for(int x:a) {
			
			set.add(x);
		}
		
		System.out.println(set);
		
		
		// convert set back to array
		
		int[] result=new int[set.size()];
		
		int i=0;
		
		for(int num:set) {
			
			result[i++]=num;
		}
		
		System.out.println(Arrays.toString(result));
	}

}
