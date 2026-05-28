package stringOperations;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FirstNonrepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//withoutcollection
		
		String s="AAAHBCD";
		
		Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
		
				map.put(ch,map.getOrDefault(ch, 0)+1);

			}
		
		System.out.println(map);
		
		for(Entry<Character,Integer> entryset:map.entrySet()) {
			
			if(entryset.getValue()==1) {
				
				System.out.println(entryset.getKey());
				
				break;
			}
			
			
		}
		}

	
}