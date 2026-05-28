package array;

import java.util.Arrays;

public class DuplicateElements_Correct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// remove duplicate from sorted array
		
	int[] a= {10,9,6,3,3,3,6,9,9,9,9};
	
	//Arrays.sort(a);
		
	for(int i=1; i<a.length;i++) {
			
				if(a[i]==a[i-1]) {
					
					System.out.println(a[i]);
					
					while(i<a.length-1&& a[i]==a[i+1]) {
						
						i++;
						
					}
				}
			}
		}

	}


