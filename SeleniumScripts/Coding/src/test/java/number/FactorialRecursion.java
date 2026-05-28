package number;

public class FactorialRecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//5*4*3*2*1
		
		System.out.println("Factorial is "+factorial(5));

	}

	private static int factorial(int n) {
		// TODO Auto-generated method stub
		
		if(n==1) {
			
			return 1;
		}
		
		else {
			
			return(n*(factorial(n-1)));
			
			//5*factorial(4)
			//5*4*factorial(3)
			
			//5*4*3*factorial(2)
			
			//5*4*3*2*factorial(1)
			
			//5*4*3*2*1
			
		}
	}

}
