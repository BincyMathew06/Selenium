package array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DuplicateElementsHashSet3 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {3,4,7,8,9,9,3,9};
		
		Arrays.sort(a);
	        
	        Set set=new HashSet();
	        
	        for(int i=0; i<a.length;i++){
	            
	            if(set.add(a[i])==false){
	                System.out.println(a[i]);
	                while(i<a.length-1 && a[i]==a[i+1]){
	                   i++;
	                }
	            }
	        }
	}
}
