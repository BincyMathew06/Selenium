package Interview.Interview;

public class interview1 {
	
	public static String reverse (String s) {
		
		
		String reverse="";
		
		String[] words=s.split(" ");
	
		
			
		for(String word:words) {
			
			for(int i=word.length()-1;i>=0;i--) {
				
				char ch=word.charAt(i);
				
				reverse=reverse+ch;
					
		}
		   reverse=reverse+" ";
		}
			

		return reverse;
	}
	

	public static void main(String[] args) {
		//string parameter ,
		
		/*Input: "This is very nice    day"
	    Output; "day    nice very is This"*/
		
		//sihT si ecin    yad
		
		String s="This is very nice    day ";
		
		System.out.println(reverse(s));

	}

}
