package array;

public class MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//7.	Find Missing Number in an Array (1 to N) (Given N-1 elements)
		
		int a[]= {1,2,3,5};
		
		int Arraysum=0;
		
		int n=a.length+1;
		
		int totalsum=n * (n + 1) / 2; 
		
		System.out.println(totalsum);
		for(int x: a) {
			
			Arraysum=Arraysum+x;
			
			
		}
		
		System.out.println(Arraysum);
		
		int missingnumber=totalsum-Arraysum;
		
		System.out.println("Missing Number is"+missingnumber);

	}

}
