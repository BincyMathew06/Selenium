package stringOperations;

import java.util.HashMap;
import java.util.Map;

public class OccuranceWordInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Priyanka is a good good trainer";
		
		String[] s1=s.split(" ");
		
		Map<String,Integer> map=new HashMap<String,Integer>();
		
		for(int i=0;i<s1.length;i++) {
			
			
			map.put(s1[i],map.getOrDefault(s1[i], 0)+1);
			
		}
		
		
		for (String k: map.keySet()) {
			
			System.out.println(k + "  "+map.get(k));
		}
		
		System.out.println("test*********");
		
		for (String k: map.keySet()) {
			
			if(map.get(k)>1) {
				
				System.out.println(k + "  "+map.get(k));
			}
		}

	}

}
