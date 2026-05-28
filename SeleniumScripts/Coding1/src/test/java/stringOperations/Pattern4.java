package stringOperations;

import java.util.Stack;
//revers eonly alphabetic part
public class Pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		        String s="itest59@auto"; //o/p : tseti@59otua
		        StringBuilder sb=new StringBuilder();
		        Stack<Character> stack=new Stack<Character>();
		        for(int i=0;i<s.length();i++){
		            
		            char c=s.charAt(i);
		            if(Character.isAlphabetic(c)){
		                stack.push(c);
		            }
		            else{
		                
		                while(stack.size()>0){
		                    sb.append(stack.pop());
		                }
		                sb.append(c);
		            }
		        }
		        
		        while(stack.size()>0){
		            sb.append(stack.pop());
		        }
		        
		        System.out.println(sb.toString());
		    }

	}


