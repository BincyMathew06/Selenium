package collectionExamples;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		TreeSet<String> list=new TreeSet<String>();
		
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
