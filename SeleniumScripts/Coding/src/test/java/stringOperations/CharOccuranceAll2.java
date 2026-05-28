package stringOperations;

public class CharOccuranceAll2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java";

		int count=0;
		
		int[] arr=new int[256];

		
		for(char c:s.toCharArray()) {
		
			arr[c]++;
		}
		
		
		
		
for(int i=0;i<256;i++) {
			
			if(arr[i]>0) {
				
				System.out.println((char)i+":" +arr[i]);
				
				
			}
		}
		

	}

}
