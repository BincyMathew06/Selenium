package array;

import java.util.ArrayList;
import java.util.List;

public class ArrayUnionArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {4,6,7,8,9,10,4};
		
		int[] b= {6,7,8,9,20,3,1};
		
		List list=new ArrayList<Integer>();
		
		
		for(int x:a) {
			
			list.add(x);
		}
		
      for(int y:b) {
			
			list.add(y);
		}

System.out.println(list);
	}

}
