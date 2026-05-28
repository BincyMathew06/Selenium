package array;

import java.util.ArrayList;
import java.util.List;

public class ArrayUnion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {4,6,7,8,9,10,4};
		
		int[] b= {6,7,8,9,20,3,1};
		
		int[] c=new int[a.length+b.length];
		
		
        for(int i=0;i<a.length;i++) {
        	
        	c[i]=a[i];
        }
        
        for(int j=0;j<b.length;j++) {
        	
        	c[a.length+j]=b[j];
        }
	
        
        for(int k:c) {
        	
        	System.out.print(k+" ");
        }
	}

}
