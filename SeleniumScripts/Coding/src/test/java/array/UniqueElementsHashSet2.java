package array;

import java.util.HashSet;
import java.util.Set;

public class UniqueElementsHashSet2 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
	int[] a= {3,4,7,8,9,9,9,3,9};
	
	HashSet set=new HashSet();
	
	for(int i=0;i<a.length;i++) {
		
		if(set.add(a[i])==true) {
			
			System.out.println(a[i]);
		}
	}
	
	}

}
