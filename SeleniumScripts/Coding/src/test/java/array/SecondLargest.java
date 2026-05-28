package array;

public class SecondLargest {

	public static void main(String[] args) {
		
		int[] a= {6,9,2,5,4,6,9};
		
		int largest=a[0];
		int secondlargest=a[0];
		
		for (int num: a) {
			
			if(num>largest) {
				
				secondlargest=largest;
				largest=num;
				
			} else if(num>secondlargest && num!=largest ) {
				
				num=secondlargest;
			}
		}
		
 System.out.println("Second Largest Element is " +secondlargest);
	}

}
