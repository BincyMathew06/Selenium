package number;

import java.util.Scanner;

//153

public class ArmstrongNumber {
	
	static int power(int n, int r) {
		int c, p = 1;
		for (c = 1; c <= r; c++) p = p*n;
		return p;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int n, sum = 0, temp, remainder, digits = 0;
		Scanner in = new Scanner(System.in);
		System.out.println("Input a number to check if it is an Armstrong number");
		n = in.nextInt(); temp = n;
		// Count number of digits
		while (temp != 0) { digits++;
		temp = temp/10;
		}
		temp = n;
		while (temp != 0) { remainder = temp%10;
		sum = sum + power(remainder, digits); temp = temp/10;
		}

		if(n==sum) {
			
			System.out.println(n+ " is an Armstrong nUmber");
		}
		
		else {
			
			System.out.println(n+ " is not an Armstrong nUmber");
		}
		
	
	}

}
