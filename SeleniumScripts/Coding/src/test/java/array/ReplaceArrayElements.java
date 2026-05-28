package array;

public class ReplaceArrayElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {8,9,5,11,6,1,7,6};
//output 11,11,11,-1,7,-1

// take the pair 8,9   gratest after that  11 11
//9, 5     11 
//11 -1
//6 7
//1 -1
//7 -1
//6 -1

int size=a.length;

int maxFromRight=a[size-1];

	}

}
