package Interview.Interview;

import java.util.Arrays;

public class in4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
String input = "This is very nice    day";
        
        // Split into words based on spaces
        String[] words = input.trim().split("\\s+");
        System.out.println(Arrays.toString(words));
       // String[] words1 = input.split("\\s+");
		//System.out.println(Arrays.toString(words1));
		
        StringBuilder sb = new StringBuilder();
        int spaceCount = 0;
        int wordIndex = words.length - 1;
        
        for (int i = input.length() - 1; i >= 0; i--) {
            char c = input.charAt(i);
            if (c == ' ') {
                spaceCount++;
            } else {
                // Write spaces before the word if any
                for (int s = 0; s < spaceCount; s++) {
                    sb.append(' ');
                }
                spaceCount = 0;
                // Append the reversed word
                //sb.append(words[wordIndex--]);
                sb.append(words[wordIndex--]);
                // Skip the length of this word in the original traversal
                i -= words[wordIndex+1].length() - 1;
            }
        }
        
        System.out.println(sb.toString());


	}

}
