package collectionExamples;

import java.util.Hashtable;
import java.util.Map;


public class HashTableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hashtable<Integer,String> map=new Hashtable<Integer,String>();
		
		map.put(1000,"Rajendra");
		map.put(101,"Lamror"); 
		map.put(102,"Technolamror");
		
		for(Map.Entry<Integer, String>m :map.entrySet()) {
			
			System.out.println(m.getKey()+ " "+m.getValue());
		}

	}

}
