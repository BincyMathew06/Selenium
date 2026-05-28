package stringOperations;

public class ToggleLowerCasetoUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hello World1";
		
		StringBuilder sb=new StringBuilder();
		
		for(char c:s.toCharArray()) {
			
			if(Character.isLowerCase(c)) {
				
			
				sb.append(Character.toUpperCase(c));
			}
			
			else if (Character.isUpperCase(c)) {
				
				
				sb.append(Character.toLowerCase(c));
			}
			
			else {
				
				sb.append(c);
			}
		}

		
		System.out.println(sb);
		
		System.out.println("Original String is "+s);
		
		System.out.println("Converted String is "+sb.toString());
	}

}
