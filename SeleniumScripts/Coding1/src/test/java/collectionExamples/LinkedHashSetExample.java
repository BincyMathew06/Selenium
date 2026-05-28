package collectionExamples;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedHashSet<String> list=new LinkedHashSet<String>();
		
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
