package java_coding.stringQuestions;

public class StringRotationCheck {
    public static void main(String[] args) {
        // Test cases
        String s1 = "abcd";
        String s2 = "cdab";

        System.out.println("Are rotations: " + areRotations(s1, s2)); // true

        s1 = "aab";
        s2 = "aba";
        System.out.println("Are rotations: " + areRotations(s1, s2)); // true

        s1 = "abcd";
        s2 = "acbd";
        System.out.println("Are rotations: " + areRotations(s1, s2)); // false
    }

    public static boolean areRotations(String s1, String s2) {
        // Check if lengths are equal and strings are non-empty
        if (s1.length() != s2.length() || s1.isEmpty() || s2.isEmpty()) {
            return false;
        }

        // Concatenate s1 with itself
        String concatenated = s1 + s1;

        // Check if s2 is a substring of concatenated string
        return concatenated.contains(s2);
    }
}
