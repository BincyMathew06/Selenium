package array;

import java.util.HashSet;

public class RemoveDuplicateStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s[]= {"banana" ,"apple","apple"};
		
		HashSet<String> set=new HashSet<String>();
		
		for(String s1:s) {
			
			set.add(s1);
		}
		
		System.out.println(set);

	}

}
