package array;

import java.util.HashSet;
import java.util.Set;

public class ArrayUnionHashSet {
	
	// union with out duplicates

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= { 4,5,6,6,7};
		int[] b= {3,4,6,7,8};
		
		Set<Integer> set1=new HashSet<Integer>();
		
		for(int x:a) {
			
			set1.add(x);
		}
		
for(int y:b) {
			
			set1.add(y);
		}
		

System.out.println(set1);
		
	}
	
	
	

}
