package array;

public class Maxpdt2Numbers {


	private static void maxprdt(int[] a) {
		
		int largest=a[0];
		int secondlargest=a[0];
		
		for(int num:a) {
			
			if(num>largest) {
				
				secondlargest=largest;
				largest=num;
				
			}
			else if(num>secondlargest && num!=largest) {
				
				secondlargest=num;
			}
		}
		
		int product=largest*secondlargest;
		
		System.out.println("product is " +product);
		
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {10,30,2,5,6,8,40};
		
		maxprdt(a);

	}

}
