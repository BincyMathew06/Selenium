package lamdaExample;

public class SingletonExample {
	
	private static SingletonExample instance;
	
	
	// define private cons
	
	private SingletonExample() {
		
		
	}
	
	//create a method it should return object
	//object created it will return same object
	public static SingletonExample getInstance() {
		
		
	if(instance==null) {
		
		instance=new SingletonExample(); //object creation
	}
	return instance;
	}
	
	
	public void displaymessage() {
		
		System.out.println("browser info");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SingletonExample newobj=new SingletonExample();

	}

}
