package stringOperations;

public class CaluculateSumofNumbersSentence2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="123Bincy56 00hfjhf 000jh";
		
		String s1="";
		
		for(int i=0;i<s.length();i++) {
			
			
			if(s.charAt(i)!=' ') {
				
				s1=s1+s.charAt(i);
			}
		}
		
		System.out.println(s1);
	
		char[] a=s1.toCharArray();
		
		int sum=0;
		for(int i=0;i<s1.length();i++) {
			
			if(Character.isDigit(a[i])) {
				
				int k=Character.getNumericValue(a[i]);
				
				sum=sum+k;
			}
		}
		
		System.out.println(sum);
	}

}
