package collectionExamples;
import java.util.ArrayList;
import java.util.Iterator;

public class LinkedListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> list=new ArrayList<String>();
		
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
