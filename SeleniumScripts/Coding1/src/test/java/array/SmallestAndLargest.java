package array;

public class SmallestAndLargest {

	public static void main(String[] args) {
		
		int[] a= {3,1,8,1,10,8,7};
		
		int smallest=a[0];
		
		int largest=a[0];
		
		for(int num:a) {
			
			if(num>largest) {
				
				largest=num;
			}
			else if (num<smallest) {
				
				smallest=num;
			}
		}
		
     System.out.println("Largest Element is " +largest );
     System.out.println("Smallest Element is " +smallest );
     
	}

}
