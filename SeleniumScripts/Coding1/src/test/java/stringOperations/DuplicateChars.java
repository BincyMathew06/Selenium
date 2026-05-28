package stringOperations;

import java.util.HashMap;
import java.util.Map;

public class DuplicateChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="priyanka";
		
		Map<Character,Integer> map=new HashMap<Character,Integer>();
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
			
		}
		
		
		for(Character k: map.keySet()) {
			
		   if(map.get(k)>1) {
			   
			   System.out.println(k +" " +map.get(k));
		   }
		}

	}

}
