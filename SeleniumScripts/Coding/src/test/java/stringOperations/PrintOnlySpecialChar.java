package stringOperations;

public class PrintOnlySpecialChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String s="Bincy123$%";
	        
	        StringBuilder alphabets=new StringBuilder();
	         StringBuilder digit=new StringBuilder();
	          StringBuilder specialchar=new StringBuilder();
	        
	        for(Character c:s.toCharArray()){
	        
	            if(Character.isAlphabetic(c)){
	                
	                alphabets.append(c);
	            }
	            
	            else if(Character.isDigit(c)){
	                
	                digit.append(c);
	                
	            }
	            
	            else{
	                
	                specialchar.append(c);
	            }
	        }
	        
	        System.out.println(specialchar.toString());

	}

}
