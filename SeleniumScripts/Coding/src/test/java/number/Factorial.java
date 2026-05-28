package number;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number ,fact=1;
		
		System.out.println("Enter the Number");
		
		Scanner sc=new Scanner(System.in);
		
		number=sc.nextInt();
		
		for (int i=1;i<=number;i++) {
		
		fact=fact*i;
	
		}
		
		System.out.println("factorial of the number " +fact);
	}
	
	

}
