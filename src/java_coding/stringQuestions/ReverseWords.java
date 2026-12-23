package java_coding.stringQuestions;

public class ReverseWords {
    public static void main(String[] args) {
        // Test cases
        String str1 = "i.like.this.program.very.much";
        String str2 = "..geeks..for.geeks.";
        String str3 = "...home......";

        System.out.println("Reversed words: " + reverseWords(str1));
        System.out.println("Reversed words: " + reverseWords(str2));
        System.out.println("Reversed words: " + reverseWords(str3));
    }
    
    public static String reverseWords(String str) {
    	String[] parts = str.split("\\.+");
    	StringBuilder result = new StringBuilder();
    	for(int i=parts.length-1;i>=0;i--) {
    		if(!parts[i].isEmpty()) {
    			result.append(parts[i]);
    			if(i != 0) {
    				result.append(".");
    			}
    		}
    	}
    	return result.toString();
    }
}
