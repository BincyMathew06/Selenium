package array;

public class TwoSumIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//target=6
		
		int a[]= {1,5,7,-1,5};
		
		int sum=6;
		
		int count=0;
		
		for(int i=0;i<a.length;i++) {
			
			for(int j=i+1;j<a.length;j++) {
				
				if(a[i]+a[j]==sum) {
					
					count++;
					
				System.out.println(i+" "+ j);	
					
				}
				
			}
		}

		System.out.println(count);
	}

}
