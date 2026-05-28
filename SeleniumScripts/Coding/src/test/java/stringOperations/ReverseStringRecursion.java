package stringOperations;

public class ReverseStringRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="treasure";
		
		System.out.println(reverse(s));

	}

	public static String reverse(String s) {
		
		if(s.isEmpty()) {
			
			return s;
		}
		
		else {
			
			//System.out.println(s.substring(1));
			//System.out.println(" "+ s.substring(1)+s.charAt(0));
			//System.out.println("s is " +s+ " x "+s.charAt(0));
			
			return reverse(s.substring(1))+s.charAt(0);
			
			
		}
		
		
	}

}
