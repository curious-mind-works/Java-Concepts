package java_coding.stringQuestions;

public class ReverseWord {
	   public static void main(String[] args) {         
	        String str = "Java is great and Java is powerful because Java makes coding in Java easy and fun";
	        
	        // Reverse the position of words in str1
	        String[] words = str.split(" ");
	        StringBuilder reversedStr = new StringBuilder();
	        
	        for (int i = words.length - 1; i >= 0; i--) {
	            reversedStr.append(words[i]).append(" ");
	        }
	        
	        System.out.println("Reversed words: " + reversedStr.toString().trim());
	   }
}
