package number;

import java.util.Scanner;

public class Swap2Num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a ,b ,temp;
		
		System.out.println(" Enter a and b");
		
		Scanner sc=new Scanner(System.in);
		
		a=sc.nextInt();
		
		b=sc.nextInt();

		temp=a;
		a=b;
		b=temp;
		
		System.out.println("a is "+a);
		
		System.out.println("b is "+b);
		
		int z=a+b;
		
		System.out.println("Adding numbers "+z);

	}

}
