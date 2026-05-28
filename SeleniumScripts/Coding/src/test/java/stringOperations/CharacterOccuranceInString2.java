package stringOperations;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CharacterOccuranceInString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="priyanka";
		
		Map<Character,Integer> map=new HashMap<Character,Integer>();
		
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
			
	       map.put(ch,map.getOrDefault(ch, 0)+1);
		}

		System.out.println(map);
		
		for(Map.Entry<Character, Integer> entryset1: map.entrySet()) {
			
			
			System.out.println(entryset1.getKey()+ " " +entryset1.getValue());
			
		}
		
		System.out.println("Test");
		
		for(Character k: map.keySet()) {
			
			System.out.println(k +":"+map.get(k));
		}
	}

}
