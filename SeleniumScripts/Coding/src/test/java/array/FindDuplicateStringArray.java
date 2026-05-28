package array;

import java.util.HashSet;

public class FindDuplicateStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s[]= {"banana" ,"apple","apple" ,"banana","apple"};
		
		HashSet<String> set=new HashSet<String>();
		
		for(String s1:s) {
			
			if(set.add(s1)==false){
				
				
				System.out.println(s1);
				
				
			}
		}
		
		

	}

}
