package Interview.Interview;
import java.util.*;

public class InterviewQn1 {

	public static void main(String[] args) {
		
		String s="google";  //o/p:l
		
		LinkedHashMap<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		
		
		for(char c:s.toCharArray()) {
			
			
			map.put(c, map.getOrDefault(c, 0)+1);
			
			
		}
		
		
		for(char c1: map.keySet()) {
			
			
				
				System.out.println(c1+"   "+map.get(c1));
				
				
				
			}
		for(char c2: map.keySet()) {
			
			
			if(map.get(c2)==1) {
			System.out.println("first non repeating character is "+c2);
			break;
			
			}
			
			
			
		}
			
		}
		

	}


