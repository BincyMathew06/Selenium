package collectionExamples;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<String> list=new LinkedList<String>();
		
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
