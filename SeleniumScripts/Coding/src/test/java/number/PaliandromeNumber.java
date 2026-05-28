package number;

public class PaliandromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=181;
		int rev=0;
		
		int originalnumber=181;
		
		//reverse the number
		
		while(n!=0) {
			
			rev=rev*10+n%10;
			
			n=n/10;
			
		}
		
		if(originalnumber==rev) {
			
			System.out.println("Paliandrome");
		}

	}

}
