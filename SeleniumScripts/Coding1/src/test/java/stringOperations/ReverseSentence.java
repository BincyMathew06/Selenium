package stringOperations;

public class ReverseSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Welcome to Java";
		
		String[] words=s.split(" ");
		
		String ReverseWord="";
		
		for(String word:words) {
			
			for(int i=word.length()-1;i>=0;i--) {
				
				
				ReverseWord=ReverseWord+word.charAt(i);
			}
			
			ReverseWord=ReverseWord+" ";
		}
		
		
		System.out.println(ReverseWord);

	}

}
