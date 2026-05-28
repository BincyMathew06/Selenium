package stringOperations;

public class ConvertIntToString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="200";
		
		int i=Integer.parseInt(s);
		
		System.out.println(s+100);
		
		System.out.println(i+100);
		
		
		// String to Long
		
		String s1="9990449935";
		long l=Long.parseLong(s1); 
		System.out.println(l);
		
	
	String s3="23.6";
	float f=Float.parseFloat("23.6"); 
	System.out.println(f);
	
	
	String s4="23.6";
	double d=Double.parseDouble("23.6"); 
	System.out.println(d);

	}
}

