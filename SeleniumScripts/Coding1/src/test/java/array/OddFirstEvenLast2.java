package array;

import java.util.ArrayList;
import java.util.Arrays;

public class OddFirstEvenLast2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,5,6,7,8,9};
	
	      int c[] =new int[a.length];
	      int index=0;
	      
	      for(int num1:a){
	        if(num1%2!=0) {
	         c[index]=num1;
	         index++;
	        }
	      }
	     
	      for(int num2:a){
	         if(num2%2==0) { 
	         c[index]=num2;
	         index++;
	         }
	      }
	      
	      System.out.println(Arrays.toString(c));

	}


	}


