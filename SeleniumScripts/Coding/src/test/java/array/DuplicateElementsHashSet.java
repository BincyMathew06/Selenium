package array;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElementsHashSet {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
	
	int[] a= {3,4,7,8,9,9,3,9};
	
	Set uniqueElements=new HashSet();
	Set duplicateElements=new HashSet();

	
	for(int num:a) {
		
		if(uniqueElements.contains(num)){
			
			duplicateElements.add(num);
			
		}
		
		else {
			
			uniqueElements.add(num);
		}
	}
	

	
	System.out.println("Unique Elements " +uniqueElements);
	
	System.out.println("Duplicate Elements " +duplicateElements);
	
	}

}
