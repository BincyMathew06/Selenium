package array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
// sorted array
public class RemoveDuplicatesWithoutspace {

	public static void main(String[] args) {
		
		
		int nums[]= {1,1,3,4,5,6,6,6,7,7};
		
		int j=1;
		
		for (int i = 1; i < nums.length; i++) {  
            if (nums[i] != nums[i - 1]) {  // i=1 j=1  
                nums[j] = nums[i];
                j++;
            }
        }
		
		System.out.println(j);
		for (int i = 0; i < j; i++) {
            System.out.print(nums[i] + " ");
        }
		
		
	}
}
