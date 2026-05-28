package stringOperations;

import java.util.Arrays;

public class Pattern3 {
	

	public static String modifyString(String s) {
		
		char[] s1=s.toCharArray();
		
		String result="";
		
		StringBuilder lowercase=new StringBuilder();
		StringBuilder uppercase=new StringBuilder();
		StringBuilder digit=new StringBuilder();
		
		
		for(Character c:s.toCharArray()) {
			
			
			if(Character.isLowerCase(c)) {
				
				lowercase.append(c);
			}
			
			else if (Character.isUpperCase(c)) {
				
				uppercase.append(c);
				
			}
			
			else if (Character.isDigit(c))
				digit.append(c);
			}
		
		String soretdlowercase=sortString(lowercase.toString());
		String soretduppercase=sortString(uppercase.toString());
		String soretddigit=sortString(digit.toString());
		return soretdlowercase+soretduppercase+soretddigit;
		
		
		
	}
	
	
	public static String sortString(String s) {
		
		char[] s2=s.toCharArray();
		
		Arrays.sort(s2);
		
		//String s3=new String(s2);
		
		return new String(s2);
		
		//return s3;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="AcB12bCa";
		//o/p  abcABC12
		
		System.out.println(modifyString(s));
}
}
