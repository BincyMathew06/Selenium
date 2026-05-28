package stringOperations;

public class PrintOnlyAlphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 String s="Bincy123$%";
	        
	        StringBuilder alphabets=new StringBuilder();
	        
	        for(Character c:s.toCharArray()){
	            
	            
	            if(Character.isAlphabetic(c)){
	                
	                alphabets.append(c);
	                
	            }
	        }
	        
	        System.out.println(alphabets.toString());
	}

}
