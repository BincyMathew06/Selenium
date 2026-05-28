package stringOperations;

import java.util.Arrays;

public class SortStringAlphabetical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//with out sort
		
		String s="programming";
		
		char[] chArray=s.toCharArray();
		
		for(int i=0;i<chArray.length;i++) {
			
			for(int j=i+1;j<chArray.length;j++) {
				
				if(chArray[i]>chArray[j]) {
					
					char temp=chArray[j];
					
					chArray[j]=chArray[i];
					
					chArray[i]=temp;
					
					
				}
			}
		}
		
		System.out.println(Arrays.toString(chArray));
		
		System.out.println(new String(chArray));

	}

}
