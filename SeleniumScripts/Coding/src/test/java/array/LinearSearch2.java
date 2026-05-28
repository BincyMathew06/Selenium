package array;

public class LinearSearch2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a= {6,8,9,7,6,10};
		
		int number=10;
		
		boolean flag=false;
		
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]==number) {
				
				flag=true;
				
				System.out.println("Index is "+i);
				break;
			}
		}
		
if(flag) {
	
	System.out.println("Element found");
}

else {
	
	System.out.println("Element not found");
}
	}

}
