package stringOperations;

public class ReverseAlternateWords {
	
	// Function to manually reverse a word (without using StringBuilder)
    public static String manualReverse(String word) {
        char[] chars = word.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

    // Function to reverse alternate words in a string
    public static String reverseAlternateWords(String str) {
        int n = str.length();
        String result = "";
        String word = "";
        int wordIndex = 0;  // To track alternate words

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);

            // If space is encountered, process the word
            if (ch == ' ') {
                if (!word.isEmpty()) {
                    if (wordIndex % 2 == 1) {  // Reverse alternate words (odd index)
                        word = manualReverse(word);
                    }
                    result += word + " ";  // Add the processed word and space
                    word = "";  // Reset for the next word
                    wordIndex++; // Move to next word index
                }
            } else {
                word += ch; // Construct the word manually
            }
        }

        // Add the last word (if present)
        if (!word.isEmpty()) {
            if (wordIndex % 2 == 1) {
                word = manualReverse(word);
            }
            result += word;
        }

        return result;
    }
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String input = "Hello world this is Java programming";
        String output = reverseAlternateWords(input);
        System.out.println(output);

	}

}

