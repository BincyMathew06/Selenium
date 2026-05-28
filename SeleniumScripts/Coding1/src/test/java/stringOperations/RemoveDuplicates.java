package stringOperations;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Programming";
		
		StringBuilder sb=new StringBuilder();
		
		Set<Character> set=new LinkedHashSet<Character>();
		
		for(int i=0;i<s.length();i++) {
			
			set.add(s.charAt(i));
		}
		
		System.out.println(set);
		
		for(Character c:set) {
			
			sb.append(c);
		}
		
		System.out.println(sb);

	}

}
