package stringOperations;

public class RemoveSpace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="I am Auto mation tester";
        
	       // o/p 
	        
	        char[] s1=s.toCharArray();
	        String result="";
	        
	        for( int i=0; i<s1.length;i++){
	            
	            if(s1[i]!=' '){
	                
	               result=result+s1[i] ;
	            }
	            
	        }
	        
	     System.out.println(result);
	        

	}

}
