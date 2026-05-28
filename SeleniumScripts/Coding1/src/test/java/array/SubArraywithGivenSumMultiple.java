package array;

import java.util.Arrays;

public class SubArraywithGivenSumMultiple {
	
	// need solution
	
	public static void subArraySum2(int[] a, int target) {
		
		int start=0;
		int currentsum=0;
		
		for(int i=0;i<a.length;i++) {
			
			currentsum=currentsum+a[i];  // Add the current element to the window
			
			// Shrink the window from the left as long as currentSum > targetSum
			
			while (currentsum>target && start<=i) {
				
				currentsum=currentsum-a[start];
				
				start++;
			}
			
			// Check if we found the target sum
			
			if(currentsum==target) {
				
				//return new int[] {start+1,end+1} ;// Return 1-based indices 
				//return new int[] {a[start],a[i]} ;
				
				System.out.println(a[start]+","+a[i]);
				
			}
		}
		
		//return new int[]{-1};  // No subarray found
	}

	public static void main(String[] args) {
		
		
int[] a= {4,5,6,7,8,2,1};
		
		int target=9;
		
		subArraySum2(a,target);

	}

	

}
