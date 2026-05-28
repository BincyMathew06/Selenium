package array;

public class ThirdLargest {

	public static void main(String[] args) {
		
		int[] a= {4,7,9,9,0,5,3,2};
		
		int largest=a[0];
		
		int secondlargest=a[0];
		
		int thirdlargest=a[0];
		
		for(int num : a) {
			
			if(num>largest) {
				
				thirdlargest=secondlargest;
				
				secondlargest=largest;
				
				largest=num;
			}else if (num>secondlargest && num!=largest) {
				
				secondlargest=num;
			}
			
			else if (num> thirdlargest && num!=largest && num!=secondlargest) {
				
				thirdlargest=num;
			}
		}
		
		
		System.out.println("Largest elemnet is " +largest);
		System.out.println("Second Largest elemnet is " +secondlargest);
		System.out.println("Third Largest elemnet is " +thirdlargest);

	}

}
