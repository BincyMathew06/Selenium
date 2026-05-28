package array;

import java.util.HashMap;
import java.util.Map;

public class FindPairs {
	
	static void findpair(int[] a,int target) {
		
		Map<Integer,Integer> map=new HashMap<Integer,Integer>();
		
		boolean pairfound=false;
		
		for(int num:a) {
			
			int diff=target-num;
			
			if(map.containsKey(diff)) {
				
				System.out.println("Pair Found : ("+diff+ ","+num+")");
				pairfound=true;
			}
			
			map.put(num, map.getOrDefault(num, 0)+1);
		}
		
		if(!pairfound) {
			
			System.out.println("No pairs found");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
int[] a= {4,5,6,7,8,2,1};
		
		int target=9;
		
		findpair(a,target);

	}

}
