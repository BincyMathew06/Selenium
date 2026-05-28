package array;

public class LargestEleemnt {

	public static void main(String[] args) {
		
		int [] a= { 4,8,1,4,6};
		
		int largest = a[0];
		
		for(int num: a) {
			
			if(num>largest) {
				
				largest=num;
			}
			
			
		}

		
		System.out.println(largest);
	}

}
