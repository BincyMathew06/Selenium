package stringOperations;

import java.util.HashMap;

public class CountNoWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java Program";
		
		
		String[] words=s.split(" ");
		
		HashMap<String,Integer> map=new HashMap<String,Integer>();
		
		
		for(String word:words) {
			
			map.put(word, map.getOrDefault(word, 0)+1);
			
		}
				
System.out.println((map));
	}

}
