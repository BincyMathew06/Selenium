package stringOperations;

public class RemoveDuplicates2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Programming";
		
		
		
		char[] chArray=s.toCharArray();
		
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<chArray.length;i++) {
			
			boolean repeated=false;
			
			for(int j=i+1;j<chArray.length;j++) {
			
			if(chArray[i]==chArray[j]) {
				
				repeated=true;
				break;
			}
				
				
			}
			
			if(!repeated) {
				
				sb.append(chArray[i]);
			}
					
		}
		
		System.out.println(sb);

	}

}
