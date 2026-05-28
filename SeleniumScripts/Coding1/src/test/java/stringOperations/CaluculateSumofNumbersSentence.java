package stringOperations;

public class CaluculateSumofNumbersSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="123Bincy56 00hfjhf 000jh";
		
	
		char[] a=s.toCharArray();
		
		int sum=0;
		for(int i=0;i<s.length();i++) {
			
			if(Character.isDigit(a[i])) {
				
				int k=Character.getNumericValue(a[i]);
				
				sum=sum+k;
			}
		}
		
		System.out.println(sum);
	}

}
