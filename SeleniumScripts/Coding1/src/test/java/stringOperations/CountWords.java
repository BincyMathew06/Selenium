package stringOperations;
import java.util.*;

public class CountWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="java is fun and java is powerful";
		
		String[] words=s.split(" ");
		
		Map<String, Integer> countwords=new HashMap<String,Integer>();
		
		for(String word: words) {
			
			countwords.put(word, countwords.getOrDefault(word, 0)+1);
	
		}
		
		System.out.println(countwords);
		
		System.out.println("Keys which has value even number");
		
		for(Map.Entry<String,Integer> entry:countwords.entrySet()) {
			
			if(entry.getValue()%2==0) {
				
				System.out.println(entry.getKey());
			}
		}

	}

}
