package array;

//time complexity O(n)2
public class SubArraywithGivenSum {
	
	
	private static void subArraySum(int[] a ,int target) {
			
		boolean pairfound=false;
		for(int i=0;i<a.length-1;i++) {
			
			for(int j=i+1;j<a.length-1;j++) {
				
				
				if(a[i]+a[j]==target) {
					
					System.out.println(a[i]+","+a[j]);
					pairfound=true;
					
				}
				
		}
				
		}
		
		if(!pairfound) {
			
			System.out.println("No pair found");
		}
		
	}
	
	
	public static void main(String[] args) {
		
		int[] a= {4,5,6,7,8,2,1,8};
		
		int target=9;
		
		subArraySum(a,target);
		
	}

}
