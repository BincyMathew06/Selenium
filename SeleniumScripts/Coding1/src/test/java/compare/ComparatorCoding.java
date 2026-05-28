package compare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorCoding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> al=new ArrayList<Integer>();
		
		al.add(59);
		al.add(51);
		al.add(18);
		
		// sort by second digit
		
		Comparator<Integer> c=new Class1();
		
		Collections.sort(al, c);
		
		for(Integer k:al) {
			System.out.println(k);
		}

	}

}
