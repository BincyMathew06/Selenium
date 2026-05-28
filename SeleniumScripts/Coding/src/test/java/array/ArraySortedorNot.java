package array;

public class ArraySortedorNot {

	public static void main(String[] args) {
		
		int a[]= {9,8,6,5,4};
		
	    boolean ascending=true;
	    
	    boolean descending=true;
	    
	    for(int i=0;i<a.length-1;i++) {
	    	
	    	if(a[i]>a[i+1]) {
	    		
	    		ascending=false;
	    	}
	    	
	    	if(a[i]<a[i+1]) {
	    		
	    		descending=false;
	    	}
	    }
	    
	    if(ascending) {
	    	
	    	System.out.println("Array sorted in ascending order");
	    }
	    
	    else if(descending) {
	    	
	    	System.out.println("Array sorted in descending order");
	    }
       
	    else {
        	System.out.println("Array is not sorted");	
        }
 

	}

}
