package array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Intersection2Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated constructor stub
		
		int[] arr1 = {1, 2, 2, 3, 4};
        int[] arr2 = {2, 2, 4, 6};

        List<Integer> intersection = new ArrayList<Integer>();
        Map<Integer, Integer> countMap = new HashMap<Integer ,Integer>();

        for (int num : arr1) {
        	
            countMap.put(num, countMap.getOrDefault(num,0)+1);
        }
        
        //System.out.println(countMap);

        for (int num1 : arr2) {
            if (countMap.containsKey(num1) && countMap.get(num1) > 0) {
                intersection.add(num1);
                
            }
        }

        System.out.println(intersection); // Output: [2, 2, 4]
        System.out.println(countMap);
	}

}
