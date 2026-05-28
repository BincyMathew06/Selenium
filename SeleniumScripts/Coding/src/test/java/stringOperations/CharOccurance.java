package stringOperations;

public class CharOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java";

		int count=0;

		
		for(Character ch:s.toCharArray()) {
			
			if(ch.equals('a')) {
				
				count++;
			}
			
		}
		
		System.out.println("count of a " +count);

	}

}
