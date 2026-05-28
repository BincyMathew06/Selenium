package array;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingElement {
	
	public static int NonRepeatingElement(int[] a) {
		
		Map<Integer,Integer> frequencyMap=new HashMap<Integer,Integer>();
		
		
		for(int num: a) {
			
			frequencyMap.put(num,frequencyMap.getOrDefault(num, 0)+1);
		}
		
		for(int num:a) {
			int count=0;
			
			if(frequencyMap.get(num)==1) {
				
				return num;
			
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {4,5,6,7,4,6};
		
		//o/p:5
		
		System.out.println(NonRepeatingElement(a));

	}

}
