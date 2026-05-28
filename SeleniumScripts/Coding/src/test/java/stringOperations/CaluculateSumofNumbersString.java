package stringOperations;

public class CaluculateSumofNumbersString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="123Bincy56";
		
		char[] s1=s.toCharArray();
		
		int sum=0;
		
		for(int i=0;i<s1.length;i++) {
			
			if(Character.isDigit(s1[i])) {
				
				int k=Character.getNumericValue(s1[i]);
				
				sum=sum+k;
			}
		}
		
		System.out.println("Sum is "+sum);
	}

}
