package lamdaExample;

import java.util.Arrays;
import java.util.List;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
    }
}


public class MergeLinkedList {
	

	
	public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
		if (l1 == null) return l2;
		if (l2 == null) return l1;
		if (l1.val < l2.val) {
		l1.next = mergeTwoLists(l1.next, l2);
		return l1;
		} else {
		l2.next = mergeTwoLists(l1, l2.next);
		return l2;
		}
		}
		 // Helper to convert List<Integer> to ListNode
		    public static ListNode buildLinkedList(List<Integer> values) {
		        if (values == null || values.isEmpty()) return null;

		        ListNode head = new ListNode(values.get(0));
		        ListNode current = head;
		        for (int i = 1; i < values.size(); i++) {
		            current.next = new ListNode(values.get(i));
		            current = current.next;
		        }
		        return head;
		    }

		    // Helper to print ListNode
		    public static void printList(ListNode head) {
		        while (head != null) {
		            System.out.print(head.val + " ");
		            head = head.next;
		        }
		        System.out.println();
		    }  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 List<Integer> list1 = Arrays.asList(1, 2, 6, 8, 10);
	        List<Integer> list2 = Arrays.asList(1, 4, 8, 12);

	        ListNode l1 = buildLinkedList(list1);
	        ListNode l2 = buildLinkedList(list2);

	        ListNode merged = mergeTwoLists(l1, l2);
	      System.out.print("Merged List: ");
	        printList(merged);

	}

}
