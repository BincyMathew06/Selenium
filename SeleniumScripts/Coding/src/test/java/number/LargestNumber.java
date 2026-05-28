package number;

import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter first number");
		
		int num1=sc.nextInt();
		

		System.out.println("Enter second number");
		
		int num2=sc.nextInt();
		

		System.out.println("Enter third number");
		
		int num3=sc.nextInt();
		
		int largest=num1;
		
		if(num2>largest) {
			
			largest=num2;
		}
		
		if(num3>largest) {
			
			largest=num3;
		}
		
      System.out.println("largest number is "+largest);
	}

}
