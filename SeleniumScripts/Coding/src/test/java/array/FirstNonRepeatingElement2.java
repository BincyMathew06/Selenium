package array;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingElement2 {
	
	//nth occurance
	
	public static void NonRepeatingElement(int[] a) {
		
		int count=1;
		
		
		Map<Integer,Integer> frequencyMap=new HashMap<Integer,Integer>();
		
		
		for(int num: a) {
			
			frequencyMap.put(num,frequencyMap.getOrDefault(num, 0)+1);
		}
		
		for(int num:a) {
			
		
			if(frequencyMap.get(num)==1 && count==2) {
				
			
				System.out.println(num);
				count++;
			
			}
			
			while (frequencyMap.get(num)==1 && count<2){
				count++;
			    break;
				
			}
		}
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {4,5,6,7,4,6,8,7,9};
		
		//o/p:5
		
		NonRepeatingElement(a);

	}

}
