package stringOperations;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccuranceInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="priyanka";
		
		Map<Character,Integer> map=new HashMap<Character,Integer>();
		
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
			
			if(!map.containsKey(ch)) {
				
				map.put(ch,1);
			}
			
			else {
				
				map.put(ch,map.get(ch)+1);
			}
			
		}

		System.out.println(map);
		
		for(Map.Entry<Character, Integer> entryset1: map.entrySet()) {
			
			
			System.out.println(entryset1.getKey()+ " " +entryset1.getValue());
			
		}
	}

}
