package stringOperations;

import java.util.Arrays;

public class SortString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sort
		
		String s="programming";
		
		char[] chArray=s.toCharArray();
		
		Arrays.sort(chArray);
		//System.out.println(Arrays.toString(chArray));
		
		System.out.println(new String(chArray));

	}

}
