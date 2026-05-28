package stringOperations;

public class ReverseSentence2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Welcome to Java";
		
		String[] words=s.split(" ");
		
		String ReverseString="";
		
		for(String word:words) {
			
			String ReverseWord="";
			
			for(int i=word.length()-1;i>=0;i--) {
				
				
				ReverseWord=ReverseWord+word.charAt(i);
			}
			
			ReverseString=ReverseString+ReverseWord+" ";
		}
		
		
		System.out.println(ReverseString);

	}

}
