package array;

public class UniqueElements {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[]= { 1,1,1,2};
		
		for(int i=1; i<a.length; i++) {
			
			
			if(a[i]!=a[i-1]) {
				
				System.out.println(a[i]);
			
				while(i<a.length-1 && a[i]==a[i+1]) {
					
					i++;
				}
		}
		
		}

	}

}
