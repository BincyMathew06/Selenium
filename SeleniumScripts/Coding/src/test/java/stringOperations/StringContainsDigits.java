package stringOperations;

public class StringContainsDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="tyibjng12";
		
		boolean digitresent=false;
		
		for(char c:s.toCharArray()) {
			
			
			if(Character.isDigit(c)) {
				
				digitresent=true;
			}
			
		
		}
		
		if(digitresent) {
			
			System.out.println("digit is present in string");
		}
		
		else {
			
			System.out.println("digit is not present in string");
		}

	}

}
