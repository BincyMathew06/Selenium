package stringOperations;

import java.net.URL;

public class getUrl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try{
			URL url=new URL("http://www.amazon.com");
			System.out.println("Protocol: "+url.getProtocol()); 
			System.out.println("Host Name: "+url.getHost()); 
			System.out.println("Port Number: "+url.getPort()); 
			System.out.println("File Name: "+url.getFile());
			}catch(Exception e){System.out.println(e);
			}
			}
		

	}


