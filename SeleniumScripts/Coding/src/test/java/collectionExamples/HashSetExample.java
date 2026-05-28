package collectionExamples;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> list=new HashSet<String>();
		
		list.add("Bincy");
		list.add("Neenoy");
		list.add("Dave");
		
		
		//iteraring through arraylist
		
		Iterator itr=list.iterator();
		
		while(itr.hasNext()) {
			
			System.out.println(itr.next());
		}

	}

}
