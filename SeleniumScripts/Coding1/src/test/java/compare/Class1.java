package compare;

import java.util.Comparator;

public class Class1 implements Comparator<Integer> {
	
	//Comparator is a functional interface

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public int compare(Integer o1, Integer o2) {
		// TODO Auto-generated method stub
		
		if(o1%10>o2%10) {
			
			return 1; //swap
		}
		return -1; //no swap
	}

	// if(o1/10>o2/10)  for first digit
	
	
	//descending order
	
/*	@Override
	public int compare(Integer o1, Integer o2) {
		// TODO Auto-generated method stub
		
		if(o1<o2) {  //less than
			
			return 1; //swap
		}
		return -1; //no swap
	}*/
	


}
