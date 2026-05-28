package stringOperations;

import java.security.SecureRandom;

public class RandomString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 SecureRandom random=new SecureRandom();
		 
		 int num=random.nextInt(1000000);
		 
		 String formatted=String.format("%6d", num);
		 
		 System.out.println(formatted);

	}

}
