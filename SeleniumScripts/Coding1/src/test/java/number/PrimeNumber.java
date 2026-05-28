package number;

import java.util.Scanner;

public class PrimeNumber {
	
	static boolean isPrime(int number) {
		
		if(number<=1) {
			
			return false;
		}

		
		for(int i=2;i<=number/2;i++) {
			
			if(number%i==0) {
				
				return false;
			}
			
			
		}
		
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		System.out.println(isPrime(13));
		
		//int number=13;
		
		Scanner sc=new Scanner(System.in);
		
		int number=sc.nextInt();
		
		
	if(isPrime(number)) {
			
			System.out.println(number+ " is Prime number");
		}
		
		else {
			
			System.out.println(number+ " is not Prime number");
			}
	}

}
