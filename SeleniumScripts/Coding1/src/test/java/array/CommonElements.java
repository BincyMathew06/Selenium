package array;

import java.util.ArrayList;

public class CommonElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {5,8,9,9,0,1,0};
		int[] b= {5,8,9,9,0,1,7};
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		
		for(int i=0;i<a.length;i++) {
			
			
			for(int j=0;j<b.length;j++) {
				
				
				if(a[i]==b[j]) {
					
					if(!list.contains(a[i])) {
						
						list.add(a[i]);
						
					}
					
					
					
				}
			}
		}
		
		System.out.println(list);

	}

}
