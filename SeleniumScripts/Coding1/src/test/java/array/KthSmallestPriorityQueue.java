package array;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallestPriorityQueue {
	
	
	private static int findKthsmallest(int[] a, int n, int k) {
		// Create a max heap (priority queue)
		
		 PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());
		 
	
	        // Iterate through the array elements
		
		for(int i=0;i<n;i++) {
			
			maxHeap.add(a[i]);
			
			System.out.println(maxHeap);
			
			// If the size of the max heap exceeds K, remove the largest element
			
			if(maxHeap.size()>k) {
				
				System.out.println("jjkj"+maxHeap);
				
				maxHeap.poll();
			}
	        // Return the Kth smallest element (top of the max heap)
		}	
	        return maxHeap.peek();


			
		}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=8;
		int a[]= { 0,1,2,3,4,5,6,7};
		
		int k=6;
		
		System.out.println("Kth smallest elenment is"+findKthsmallest(a,n,k));

	}

	

}
