package stringOperations;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="tea";
		String s2="eate";
		
		
		if(s1.length()!=s2.length()) {
			
			System.out.println("Not Anagram");
			

		}
		
		else {
		
		char[] ArrayS1=s1.toLowerCase().toCharArray();
		char[] ArrayS2=s2.toLowerCase().toCharArray();
				
				
		Arrays.sort(ArrayS1);
		
		Arrays.sort(ArrayS2);
		
		if(Arrays.equals(ArrayS1,ArrayS2)) {
			
			System.out.println("Anagram");
		}
		
		else {
			
			System.out.println("Not Anagram");
		}
		}
	}

}
