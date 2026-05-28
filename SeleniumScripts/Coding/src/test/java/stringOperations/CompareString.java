	package stringOperations;

import java.util.Scanner;

public class CompareString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter first String");
		
		//String s1=sc.nextLine();
		
		String s1=sc.nextLine();
		
System.out.println("Enter Second String");
		
		String s2=sc.nextLine();
		
		
		if(s1.compareTo(s2)>0) {
			
			System.out.println("First String is grateter than second");
		}
		
		else if (s1.compareTo(s2)<0){
			
			System.out.println("First string is smaller than second");
		}
		
		else {
			
			System.out.println("Both Strings are equal");
		}

	}

}
