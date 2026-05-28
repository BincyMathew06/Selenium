package array;

import java.util.PriorityQueue;
import java.util.Collections;

public class PriorityQueueEx {
    public static void main(String[] args) {
        // Create a max heap (priority queue) using a custom comparator
        PriorityQueue<Integer> maxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());

        // Add elements to the max heap
        maxHeap.add(45);
        maxHeap.add(10);
        maxHeap.add(20);
        maxHeap.add(30);
        maxHeap.add(35);

        // Print the max heap (elements are not necessarily in sorted order)
        System.out.println("Max Heap: " + maxHeap);

        // Get the maximum element (root of the heap)
        System.out.println("Maximum element: " + maxHeap.peek());

        // Remove the maximum element
        System.out.println("Removed element: " + maxHeap.poll());

        // Print the updated max heap
         System.out.println("Max Heap after removal: " + maxHeap);
         
         
         
         PriorityQueue<Integer> p = new PriorityQueue<Integer>(Collections.reverseOrder());

         // Add elements to the queue
         p.add(3);
         p.add(10);
         p.add(7);
         p.add(2);
         
         System.out.println(p);

         // Print the head of the queue
         System.out.println("Head of Queue : " + p.peek());
    }
}