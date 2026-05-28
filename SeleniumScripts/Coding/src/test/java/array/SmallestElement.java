package array;

public class SmallestElement {

	public static void main(String[] args) {
		
		int[] a= {3, 5, 7, 2, 8, -1, 4};
		
		int smallest=a[0];
		
		for(int num:a) {
			
			if(num<smallest) {
				
				smallest=num;
			}
		}
		
		System.out.println("Smallest element is "+smallest);

	}

}
