package stringOperations;

import java.util.LinkedHashMap;
import java.util.Map;

public class LongestSubstringNoRepeatingChars {

	
	// i/p  abbac  bac length 3
	//i/p abcabcbb  abc length 3
	
	
	//i/p java  jav length : 3
	
	


	public static void main(String[] args) {
		
		
		LongestSubstring("abcbbac");

	}
	
static void LongestSubstring(String s) {
	
	String LongestSubstring=null;
	
	//StringBuilder LongestSubstring=new StringBuilder();
	
	int LongestSubstringLength=0;
	
	Map<Character ,Integer> map=new LinkedHashMap<Character,Integer>();
	
	char []arr=s.toCharArray();
	
	for(int i=0;i<arr.length;i++) {
		
		char ch=arr[i];
		
		System.out.println("test " +ch);
		//a
		
		if(!map.containsKey(ch)) {
			
			map.put(ch, i);
			
			System.out.println("test" +map);
			//(a ,0) ,(b,1) ,
		}
		
		else {
			
			i=map.get(ch);
			
			System.out.println(i);
			map.clear();
			
			System.out.println("test "+map);
			//i=1;
		}
		
		if(map.size()>LongestSubstringLength) {
			
			System.out.println("test");
			LongestSubstringLength=map.size();
			LongestSubstring=map.keySet().toString();
			
		}
	}
	
	
	
	System.out.println(LongestSubstring);
	
	System.out.println(LongestSubstringLength);
	//StringBuilder sb=new StringBuilder(LongestSubstring.toString());
	
	
		
	//System.out.println(sb.toString());
		
	}
	

}
