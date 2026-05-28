package number;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		
		int number=sc.nextInt();
		
		int rev=0;
		
		while(number!=0) {
			
			rev=rev*10+number%10;
			
			number=number/10;
			
		}

		
		System.out.println("Rverse of the number is"+rev);
	}

}
