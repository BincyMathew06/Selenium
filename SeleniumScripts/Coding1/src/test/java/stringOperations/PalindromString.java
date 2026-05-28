package stringOperations;

public class PalindromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Madam";
		String s1=s.toLowerCase();
		
		String rev="";
		
		for(int i=s1.length()-1;i>=0;i-- ) {
			
			rev=rev+s1.charAt(i);
		}
		
		if(rev.contentEquals(s1)) {
			
			System.out.println("Paliandrome");
		}
		
		else {
			
			System.out.println("Not paliandrome");
		}

	}

}
