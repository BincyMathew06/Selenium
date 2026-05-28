package array;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateElementsLinkedHashSet {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
	
	int[] a= {3,4,7,8,9,9,3,9};
	
	Set set=new LinkedHashSet();
	
	Set duplicates=new LinkedHashSet();
	
	for(int i=0;i<a.length;i++) {
		
		if(set.add(a[i])==false) {
			
			duplicates.add(a[i]);
		}
	}
	
System.out.println("duplicate elements "+duplicates);
	
	System.out.println("Unique Elements " +set);
	
	}

}
