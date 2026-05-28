package stringOperations;

import java.util.Arrays;

public class ReplaceCharwithOccurance2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//INPUT  OPENTEXT
		
		//OUTPUT  OPEN1EX2
		
		String input="opentext";
		
		char chartoreplace='t';
		
		char[] chArray=input.toCharArray();
		
		int count=1;
		
		if(input.indexOf(chartoreplace)==-1){
			
			System.out.println("Character is not present");
		}
		
		
		for(int i=0;i<chArray.length;i++) {
			
			if(chArray[i]==chartoreplace) {
			
			chArray[i]=String.valueOf(count).charAt(0);
			
			count++;
			
			
			}
		}
		
		System.out.println(Arrays.toString(chArray));

	}



}
