package array;

import java.util.ArrayList;

public class CommonElemnets2dim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int []a= {1,3,5,6,6,7};
		int []b= {1,3,8,9,9,6,7};
		
		ArrayList common=new ArrayList();
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b.length;j++) {
				
				if(a[i]==b[j]) {
					
					if(!common.contains(a[i])) {
					
					common.add(a[i]);
					}
				}
			}
			
			
		}
		
		System.out.println(common);

	}

}
