package number;

import java.util.Scanner;

public class Swap2NumTemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a ,b;
		
		System.out.println(" Enter a and b");
		
		Scanner sc=new Scanner(System.in);
		
		a=sc.nextInt();
		
		b=sc.nextInt();
		
		a=a+b;
		
		b=a-b;
		
		a=a-b;
		
		System.out.println("a is "+a);
		
		System.out.println("b is "+b);
		
		a=a*b;
		b=a/b;
		a=a/b;
		
System.out.println("a is "+a);
		
		System.out.println("b is "+b);

	}

}
