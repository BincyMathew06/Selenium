package array;

public class MajorityElement {
	
	private static int majorityElement(int[] a) {
		
		
		int n=a.length;
        // Loop to consider each element as a candidate for majority

		for(int i=0;i<n;i++) {
			
			int count=0;
			
            // Inner loop to count the frequency of arr[i]

			
			for(int j=0;j<n;j++) {
				
				
				if(a[i]==a[j]) {
					
					count++;
				}
			}
			if (count>n/2) {
				
				return(a[i]);
			
			
			}
			
		}
		return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,2,2,3};
		
		System.out.println(majorityElement(a));

	}

	

}
