package lamdaExample;

public class SingletonExample2 {
	
	private static final SingletonExample2 instance=new SingletonExample2();
	
	
	// define private cons
	
	private SingletonExample2() {
		
		
	}
	
	//create a method it should return object
	public static SingletonExample2 getInstance() {
		
	return instance;
	}
	
	
	public void displaymessage() {
		
		System.out.println("browser info");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
