package stringOperations;

public class Star {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int row,numberofStars;
		
		for(row=1; row<10;row++){
			
			for(numberofStars=1;numberofStars<=row;numberofStars++) {
				
				System.out.print("*");
			}
			
			System.out.println();
		}

	}

}
