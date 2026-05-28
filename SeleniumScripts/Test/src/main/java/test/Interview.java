package test;

import java.util.HashMap;
import java.util.Map.Entry;

public class Interview {

	public static void main(String[] args) {
		
		// name and Age   >18    reverify  name available  Print name and age 
		// TODO Auto-generated method stub
		
		
		
		HashMap<String,Integer>  Map= new HashMap<String,Integer>();
		HashMap<String,Integer>  Map1= new HashMap<String,Integer>();
		
		Map.put("Bincy", 30);
		Map.put("Rakesh", 18);
		Map.put("Dave", 30);
		Map.put("Ram", 16);	
		Map.put("Simi", 30);
		
	
		
		System.out.println(Map);
		
		
	
		for (Entry<String, Integer> i: Map.entrySet()) {
			
			if(i.getValue()>18)
			{
	
				System.out.println(i.getKey()+" "+i.getValue());
				
				Map1.put(i.getKey(), i.getValue());
				
				
			}	
			
		}
		
		for(String s:Map1.keySet()) {
	
		
		if(Map.containsKey(s)) {
			
			System.out.println( s+ "  The entry is present in the sytem");
		}
		}

	}

}
