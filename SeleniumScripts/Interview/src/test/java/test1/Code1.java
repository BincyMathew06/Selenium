package test1;

import java.util.Scanner;

public class Code1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=0;
		
		int a=i++;
		
		System.out.println(a);
		
		if(true) {
			
			System.out.println("True");
		}
		else {
			
			System.out.println("False");
		}
		
		int a1=10,b1=20;
		
		int x=a1>b1?a1:b1;
		System.out.println();
		int j=4;
		
		switch(j)
		
		{
		case 1:
			
			System.out.println("Monday");
		    break;
		
		case 2:
		
		System.out.println("Tuesday");
		break;
		
		default:
			
			System.out.println("default");	
	
	}
		
		Scanner sc=new Scanner(System.in);
		
		String s= sc.nextLine();
		System.out.println(s);
		
		int num=sc.nextInt();
		System.out.println(num);
		
		
		
		
		
		

	}

}
