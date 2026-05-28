package stringOperations;

public class RemoveDuplicatefromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="programming";
		
		StringBuilder sb2=new StringBuilder();
		
		for(int i=0;i<s.length();i++) {
			
			char ch=s.charAt(i);
			
			int index=s.indexOf(ch,i+1);
			
			System.out.println(ch+ " "+index);
			
			if(index==-1) {
				
				sb2.append(ch);
			}
		}
		
		System.out.println(sb2);

	}

}
