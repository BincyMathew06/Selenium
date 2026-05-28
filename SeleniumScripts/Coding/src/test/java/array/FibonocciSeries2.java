package array;

public class FibonocciSeries2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=8 , first=0,second=1 ,next=0;
		
		for(int i=0;i<n;i++) {
			
			System.out.print(first + " ");
			
			next=first+second;
			first=second;
			second=next;
	
			
		}

	}

}
