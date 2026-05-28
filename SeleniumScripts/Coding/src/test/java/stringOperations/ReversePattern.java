package stringOperations;

public class ReversePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Welcome world";
		// o/p : Welcome world world Welcome
		
		
		String[] word=s.split(" ");
		
		String rev="";
		
		for(int i=word.length-1;i>=0;i--) {
			
			rev=rev+word[i]+" ";
			
		}
		
		System.out.println(s+ " " +rev);

	}

}
