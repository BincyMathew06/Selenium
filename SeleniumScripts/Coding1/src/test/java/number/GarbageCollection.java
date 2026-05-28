package number;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class GarbageCollection {
	
	public static void main(String[] args) throws UnknownHostException {
		
		Runtime rs = Runtime.getRuntime();
		System.out.println("Free memory in JVM before Garbage Collection = "+rs.freeMemory());
		rs.gc();
		System.out.println("Free memory in JVM after Garbage Collection = "+rs.freeMemory());
		
		System.out.println(InetAddress.getLocalHost());
		
		try { rs.exec("notepad");
		}
		catch (IOException e) { System.out.println(e);
		}
	}

}
