package number;

import java.util.Random;

public class RandomNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int c;
		
		Random t=new Random();
		
		//integers in [0 ,100]
		
		for(c=1;c<=2;c++) {
			
			System.out.println(t.nextInt(1000000));
		}

	}

}
