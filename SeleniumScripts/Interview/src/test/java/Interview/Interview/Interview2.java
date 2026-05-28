package Interview.Interview;

import java.util.Arrays;

public class Interview2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Input: "This is very nice    day"
	    Output; "day    nice very is This"*/
		
		
		String s="This is very nice    day";
		
		String[] words=s.split(" ");
		
		int start=0,end=words.length-1;
		
		while(start<end) {
			
			String temp=words[start];
			words[start]=words[end];
			words[end]=temp;
			start++;
			end--;
			
			
		}
		
		System.out.println(Arrays.toString(words));

	}

}
