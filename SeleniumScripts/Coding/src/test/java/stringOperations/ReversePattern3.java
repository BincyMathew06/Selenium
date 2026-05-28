package stringOperations;

public class ReversePattern3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String s="today interview";  
	        
	       // o/p today interview interview today
	       
	       String[] s1=s.split(" ");
	        
	        String rev="";
	        
	        for (int i=s1.length-1;i>=0;i--){
	            
	            rev=rev+s1[i]+" ";
	        }
	        
	        
	        System.out.println(s+" "+rev);
	}

}
