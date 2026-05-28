package Interview.Interview;

public class in2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Input: "This is very nice    day"
	    Output; "day    nice very is This"*/
		
		
		String s="This is very nice    day";
		
		String[] words=s.split(" ");
		String rev="";
		
		for(int i=words.length-1;i>=0;i--) {
			
			rev=rev+words[i]+" ";
		}
		
		System.out.println(rev);
	

	}

}
