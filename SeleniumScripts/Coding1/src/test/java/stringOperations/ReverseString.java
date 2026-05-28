package stringOperations;

public class ReverseString {

	public static void main(String[] args) {
		
		String s="History is fun";
		
		String rev="";
		
		int length=s.length();
		
		for(int i=length-1; i>=0;i--) {
			
			
		 rev=rev+s.charAt(i);
		
		}

		
		System.out.println("Reverse of the String is " +rev);
	}

}
