package stringOperations;

public class ReverseSpecificString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 String s="I am Automation tester";
	        
	        String[] words=s.split(" ");
	        
	        String rev="";
	            
	            for(String word:words){
	                
	                if(word.equalsIgnoreCase("Automation")){
	                    
	                    for(int i=word.length()-1;i>=0;i--)
	                    {
	                        rev=rev+word.charAt(i);
	                        
	                    }
	                    rev=rev+" ";
	                }
	                
	                else{
	                    
	                    rev=rev+word+" ";
	                }
	                }
	                
	                System.out.println(rev);
	    }

	}


