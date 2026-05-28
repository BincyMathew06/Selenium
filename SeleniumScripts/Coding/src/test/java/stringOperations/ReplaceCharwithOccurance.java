package stringOperations;

import java.util.Arrays;

public class ReplaceCharwithOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//INPUT  OPENTEXT
		
		//OUTPUT  OPEN1EX2
		
		String input="opentext";
		
		char chartoreplace='t';
		

		
		int count=1;
		
		if(input.indexOf(chartoreplace)==-1){
			
			System.out.println("Character is not present");
		}
		
		else {
			
		for(int i=0;i<input.length();i++) {
			
			if(input.charAt(i)==chartoreplace) {
			
			input=input.replaceFirst(String.valueOf(chartoreplace), String.valueOf(count));
			
			count++;
			
			
			}
		}
		
		System.out.println(input);

}

	}

}
