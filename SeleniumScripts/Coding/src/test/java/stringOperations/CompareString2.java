package stringOperations;

import java.util.Scanner;

public class CompareString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="hello";
		String s2="hello"; 
		String s3="aello"; 
		String s4="hemlo";
		System.out.println(s1.compareTo(s2)); 
		System.out.println(s1.compareTo(s3)); 
		System.out.println(s1.compareTo(s4));
		
		
		
		String s13="java by TechnoLamror"; 
		System.out.println(s13.endsWith("r")); //true
		System.out.println(s13.endsWith("Lamror")); //true 
		System.out.println(s13.endsWith("lamror"));//false
		}

	}


