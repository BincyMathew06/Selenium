package stringOperations;

public class StringOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="My name is Rajendra. My name is lamror. My name is Technolamror."; 
		String replaceString=s1.replaceAll("is","was");//replaces all occurrences of "is" to "was"
		System.out.println(replaceString);
		
		String s2="java string split method by Technolamror";
		String[] words=s2.split("\\s");//splits the string based on whitespace
		//using java foreach loop to print elements of string array
		for(String w:words){ System.out.println(w);
		}
		
		// remove space from both end
		
		String s3=" Hello String ";
		System.out.println(s3+"Technolamror");//without trim() 
		System.out.println(s3.trim()+"Technolamror");//with trim()
		
		System.out.println(s3.toLowerCase());
		

	}

}
