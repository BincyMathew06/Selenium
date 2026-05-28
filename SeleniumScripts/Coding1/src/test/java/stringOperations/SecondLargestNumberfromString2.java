package stringOperations;

import java.util.ArrayList;
import java.util.List;

public class SecondLargestNumberfromString2 {


		// TODO Auto-generated method stub

		    
		    static int findSecondLargestElement(List<Integer> a){
		        
		           int largest=Integer.MIN_VALUE;
		            int secondlargest=Integer.MIN_VALUE;
		        
		        for(int i=0;i<a.size();i++){
		            
		            if(a.get(i)>largest){
		                
		                secondlargest=largest;
		                largest=a.get(i);
		            }
		            
		            else if(a.get(i)>secondlargest && a.get(i)!=largest){
		                
		                secondlargest=a.get(i);
		            }
		        }
		        
		        return secondlargest;
		        
		    }
		    
		    
		    
		  public static void main(String[] args) {
		    // str1025rts find the second largest number in the string
		    
		    String s="tr1025rts";
		    
		    ArrayList<Integer> al=new ArrayList<Integer>();

		    
		    for(Character ch:s.toCharArray()){
		        
		        if(Character.isDigit(ch)){
		            
		            int x=Character.getNumericValue(ch);
		            
		            al.add(x);
		        }
		    }
		    
		    System.out.println(al);
		    
	

		    
		   System.out.println("ScecondLargestElement is " +findSecondLargestElement(al));
		    
		
		

	}

}
