package stringOperations;

public class Pattern2 {
	
	
	public static String modifyString(String s) {
		
		char[] s1=s.toCharArray();
		
		String result="";
		
		for(int i=0;i<s1.length;i++) {
			
			
			if(Character.isLowerCase(s1[i])) {
				
				result=result+s1[i];
			}
		}
		
		
		return s;
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="AcB12bCa";
		//o/p  abcABC12
		
		
		

	}

}
