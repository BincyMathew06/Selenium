package lamdaExample;

public class SingletonExampleClass {
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//error The constructor SingletonExample() is not visible
		
		//SingletonExample newobj=new SingletonExample();
		
		//use the same instance
		SingletonExample newobj=SingletonExample.getInstance(); //one object created
		SingletonExample newobj1=SingletonExample.getInstance(); //same object will be shared
		
		newobj1.displaymessage();
		
		SingletonExample.getInstance().displaymessage();
		
		//entire application can share only one object
		
		//Webdriver driver=new chromeDriver();  // we can create using singleton class
		
		//memmory management ,consistency

	}

}
