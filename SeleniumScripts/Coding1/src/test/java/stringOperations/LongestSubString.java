package stringOperations;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {
	
	public static int lengthOfLongestSubstring(String s){
	    
	    Set<Character> set=new HashSet<Character>();
	    
	    int left=0 ,maxLen=0;
	    
	    for(int right=0;right<s.length();right++){
	        
	        while(set.contains(s.charAt(right))){
	            set.remove(s.charAt(left++));
	        }
	        
	        set.add(s.charAt(right));
	        maxLen=Math.max(maxLen,right-left+1);
	    }
	    return maxLen;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="tes";
	     
	     System.out.println(lengthOfLongestSubstring(s));
	     
	}

}
