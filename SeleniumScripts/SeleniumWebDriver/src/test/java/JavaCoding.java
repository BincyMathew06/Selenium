
public class JavaCoding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String Sentence="Java is good programmming language";
		
		String[] words=Sentence.split(" ");
		int count=0;
		int charcount=0;
		
		for(String word: words) {
			
			count++;
			
			for(int i=0;i<word.length();i++) {
				
				charcount++;
				
			}
				
				
			}
			

		System.out.println(count);
		
		System.out.println(charcount);
		
		
	}

}
