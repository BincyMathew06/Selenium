package stringOperations;

public class RemoveSpace2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="I am Auto mation tester";
     
	       
	       String[] words=s.split(" ");
	        
	        String result="";
	        
	        for (String word:words){
	            
	           result=result+word;
	        }
	        
	        
	        System.out.println(result);
	        

	}

}
