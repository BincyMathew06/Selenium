package stringOperations;

public class NoOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java Program";
		
		int count=0;
		
		String[] words=s.split(" ");
		
		
		for(String word: words) {
			
			count++;
			
		}
		
		
		System.out.println("count of words "+ count);
		
	}

}
