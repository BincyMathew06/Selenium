package stringOperations;

public class CharOccuranceAll1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Java";

		int count=0;
		
		int[] arr=new int[256];

		
		for(int i=0;i<s.length();i++) {
			
			char c=s.charAt(i);
			
			int x=(int)c;
			
			arr[x]++;
		}
		
		System.out.println("count of a " +count);
		
		
for(int i=0;i<s.length();i++) {
			
			char c=s.charAt(i);
			
			int x=(int)c;
			
			
			if(arr[x]!=0) {
				
				System.out.println(c+":" +arr[x]);
				
				arr[x]=0;
			}
		}
		

	}

}
