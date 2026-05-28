package stringOperations;

public class CountofChar {

	public static void main(String[] args) {
		// count with out space
		
		String s="yroewy tfyrt";
		
		int count=0;
		
		for(int i=0;i<s.length();i++) {
			
			if(s.charAt(i)!=' '){
			
			count++;
			}
		}
		
		System.out.println("Countof Characters" +count);

	}

}
