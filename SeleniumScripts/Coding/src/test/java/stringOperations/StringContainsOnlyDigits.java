package stringOperations;

public class StringContainsOnlyDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="123";
		
		boolean digitresent=true;
		
		for(char c:s.toCharArray()) {
			
			
			if(!Character.isDigit(c)) {
				
				digitresent=false;
			}
			
		
		}
		
		if(digitresent) {
			
			System.out.println("Only digit is present in string");
		}
		
		else {
			
			System.out.println("digit is not present in string");
		}

	}

}
