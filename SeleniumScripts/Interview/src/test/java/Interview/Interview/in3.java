package Interview.Interview;

public class in3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Input: "This is very nice    day"
	    Output; "day    nice very is This"*/
		
		
		String s="This is very nice    day";
		
		String[] words=s.split(" ");
		String rev="";
		
		for(String word:words) {
			
			for(int i=word.length()-1;i>=0;i--) {
				
				
				char ch=word.charAt(i);
				
				rev=rev+ch;
				
				
			}
			
			rev=rev+" ";
		}
	
		System.out.println(rev);

	}

}
