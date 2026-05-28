package stringOperations;

public class PatternString {
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="a2b3c1";
		//o/p  aabbbc
	
		//o/p  aabbbc
	char[] cArray=s.toCharArray();
	
	for(int i=0;i<cArray.length;i++){
	    char ch=cArray[i];
	    
	    if(Character.isAlphabetic(ch)){
	        
	       System.out.print(ch);
	    }
	    
	    else{
	        
	        int x=Character.getNumericValue(ch);
	        for(int j=1;j<x;j++){
	            
	            System.out.print(cArray[i-1]);
	        }
	    }
	}

	}

}
