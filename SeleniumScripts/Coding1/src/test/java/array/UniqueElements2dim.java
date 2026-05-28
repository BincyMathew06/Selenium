package array;

import java.util.HashSet;

public class UniqueElements2dim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int []a= {1,3,5,6,6,7};
		int []b= {1,3,8,9,9,6,6,7};
		
		HashSet set =new HashSet();
		
		for(int k: a) {
			
			set.add(k);
			
		}
	
		
    HashSet set1 =new HashSet();
		
		for(int j: b) {
			
			if(set.contains(j)) {
				
				set1.add(j);
			}
			
		}
		
		System.out.println("Unique values are" +set1);

	}

}
