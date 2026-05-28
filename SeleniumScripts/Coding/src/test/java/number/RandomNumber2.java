package number;

import java.security.SecureRandom;

public class RandomNumber2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 double number=Math.random();
	       number=number*1000000;
	       int randomNumber=(int)number;
	       
	       System.out.println(randomNumber);
	       
	       
	       SecureRandom random=new SecureRandom();
	}

}
