package stringOperations;

public class CharOccuranceAll3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String s = "Java";
	        int []wordcount = new int[256];
	        
	       
	        
	        for(int i=0;i<s.length();i++){
	             int j =(int)s.charAt(i);
	             wordcount[j]++;
	        }
	        
	        for(int i=0;i<s.length();i++){
	            int j =(int)s.charAt(i);
	            if(wordcount[j]!=0)
	            System.out.println(s.charAt(i) +" : "+ wordcount[j]);
	            wordcount[j]=0;
	        } 
		

	}

}
