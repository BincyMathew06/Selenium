package array;

import java.io.*;
import java.util.*;
public class AppleQn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		/*
		 * To execute Java, please define "static void main" on a class
		 * named Solution.
		 *
		 * If you need more classes, simply define them inline.
		 *  
		 * Write a method to perform basic string compression using
		 * the counts of repeated characters. 
		 * For example, the string aabcccccaaa would become a2b1c5a3.
		 * If the compressed string would not become smaller than 
		 * the original string, your method should return the 
		 * original string.
		 * 
		 * You can assume the string has only upper and lower 
		 * case letters (a-z).
		 * 
		 * More examples:
		 * str=aaccbcccaaa return a2b1c5a3
		 * str=aabbcc return aabbcc
		 * str=aaaa return a4
		 */

	//	class Solution {
		//  public static void main(String[] args) {

		   // String s="aabbbcccccaaa";
		    
		   // String s="aaccaa";
		    
		    String s="aaaa";
		   
		    StringBuilder result=new StringBuilder();
		    char[] cArray=s.toCharArray();
		    int count=1;

		    for(int i=1;i<cArray.length;i++){

		      if(cArray[i]==cArray[i-1]){
		         count++;
		       
		      }
		      
		      else {
		    	  
		    	  result.append(cArray[i-1]);
		    	  
		    	  if(count>=1) {
		    		   
		    		  result.append(count);
		    		  
		    	  }
		    	  
		    	  // for next character
		    	  count=1;
		      }
		  

		    }
			   // Append the last character and its count
			      result.append(s.charAt(s.length() - 1));
			        if (count >= 1) {
			        	result.append(count);
			        }

		    
	if(result.length()==s.length()) {
		
		System.out.print(s);
		
	}
		 
	else {
		
		System.out.print(result);
	}
		    
		  }
		


		// Your previous Plain Text content is preserved below:

		// This is just a simple shared plaintext pad, with no execution capabilities.

		// When you know what language you'd like to use for your interview,
		// simply choose it from the dots menu on the tab, or add a new language
		// tab using the Languages button on the left.

		// You can also change the default language your pads are created with
		// in your account settings: https://app.coderpad.io/settings

		// Enjoy your interview!

	}


