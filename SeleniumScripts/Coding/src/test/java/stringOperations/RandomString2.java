package stringOperations;

import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;

public class RandomString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Random random = new Random();
        String randomStr = Long.toString(Math.abs(random.nextLong()), 36).substring(0, 6);
        System.out.println(randomStr);
        
        
        
        SecureRandom random1 = new SecureRandom();
        String randomStr1 = Long.toString(Math.abs(random.nextLong()), 36).substring(0, 6);
        System.out.println(randomStr1);
        
        String randomStr2 = UUID.randomUUID().toString().replace("-", "").substring(0, 6);
        System.out.println(randomStr);
        

	}

}
