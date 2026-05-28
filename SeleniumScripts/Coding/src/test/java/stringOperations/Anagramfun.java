package stringOperations;

import java.util.Arrays;

//length same

//Same characters

public class Anagramfun {
	
	public static boolean Anagram(String s1,String s2) {
		
		
		if(s1.length()!=s2.length()) {
			
			return false;
		}
		
		else {
			
		char[] Arrays1=s1.toCharArray();
		char[] Arrays2=s2.toCharArray();
		
		Arrays.sort(Arrays1);
		Arrays.sort(Arrays2);
		
		
		return Arrays.equals(Arrays1, Arrays1);
		
		}
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="listen";
		String s2="silent";
		
		System.out.println(Anagram(s1,s2));
		
	}

}
