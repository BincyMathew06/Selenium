package array;

public class CompareArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,5,6,7,78};
		
		int b[]= {1,5,6,7,78};
		
		boolean flag=true;
		
		if(a.length==b.length) {
			
			for(int i=0;i<a.length;i++) {
				
				if(a[i]!=b[i]) {
					
					flag=false;
		            break;
					
				}
				
			}
			
			
		}
		
		else {
			
			flag=false;
		}

		
		if(flag) {
			
			
			System.out.println("Arrays are qual");
		}
		
		else {
			
			System.out.println("Arrays are not equal");
		}
	}

}
