package stringOperations;

import java.util.ArrayList;

public class SecondLargestNumberfromString {


		// TODO Auto-generated method stub

		    
		    static int findSecondLargestElement(int[] a){
		        
		           int largest=a[0];
		            int secondlargest=a[0];
		        
		        for(int i=0;i<a.length;i++){
		            
		            if(a[i]>largest){
		                
		                secondlargest=largest;
		                largest=a[i];
		            }
		            

		            else if(a[i]>secondlargest && a[i]!=largest){
		                
		                secondlargest=a[i];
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
		    
		// Convert ArrayList<Integer> to int[]
		        int[] a = new int[al.size()];
		        for (int i = 0; i < al.size(); i++) {
		            a[i] = al.get(i); // Unboxing Integer to int
		        }

		    
		   System.out.println("ScecondLargestElement is " +findSecondLargestElement(a));
		    
		
		

	}

}
