package stringOperations;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class ReadDataFromtxt {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
	try {
		FileInputStream fin=new FileInputStream("/Users/bincymathew/eclipse-workspace/Framework/test.txt");
		
		int i=fin.read();
		
		System.out.println((char)i);
	}
	
	catch(Exception e) {
		
		System.out.println(e);
	}

	}

}
