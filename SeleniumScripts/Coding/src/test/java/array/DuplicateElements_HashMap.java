package array;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class DuplicateElements_HashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {2,5,6,7,7,8,9,2,5,5};
		
		Map<Integer , Integer> map=new HashMap<Integer,Integer>();
		
		for(int x:a) {
		
		if(!map.containsKey(x)) {
			
			map.put(x, 1);
		}
		else {
			
			map.put(x,map.get(x)+1);
		}
			

	}
		
		
		for(Entry<Integer, Integer> x:map.entrySet()) {
			
			
			if(x.getValue()>1) {
				
				System.out.println(x.getKey()+ " "+x.getValue());
				
				//System.out.println(x.getKey());
			}
		}

}
}