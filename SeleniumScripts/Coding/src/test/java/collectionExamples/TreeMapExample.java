package collectionExamples;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer,String> map=new TreeMap<Integer,String>();
		
		map.put(1000,"Rajendra");
		map.put(101,"Lamror"); 
		map.put(102,"Technolamror");
		
		for(Map.Entry<Integer, String>m :map.entrySet()) {
			
			System.out.println(m.getKey()+ " "+m.getValue());
		}

	}

}
