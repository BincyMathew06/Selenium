package stringOperations;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteDatatoTextFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		try {
		FileOutputStream fout=new FileOutputStream("/Users/bincymathew/eclipse-workspace/Framework/test.txt");
		
		fout.write(65);
		fout.close();
		
		System.out.println("success.. by Technolamror.");
		
		}
		
		catch(Exception e)
		{
			System.out.println(e);
		
		}
	}

}
