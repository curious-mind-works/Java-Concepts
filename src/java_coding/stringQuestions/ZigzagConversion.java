package java_coding.stringQuestions;

public class ZigzagConversion {
    public static String convert(String s, int numRows) {
        // Handle edge case where zigzag pattern is not required
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        // Use a StringBuilder array to store characters for each row
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        // Traverse the string and add characters to respective rows
        for (char c : s.toCharArray()) {
            rows[currentRow].append(c);
            // Change direction at top or bottom row
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }
            currentRow += goingDown ? 1 : -1;
        }

        // Merge all rows into a single result
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(convert("PAYPALISHIRING", 3)); // Output: PAHNAPLSIIGYIR
        System.out.println(convert("PAYPALISHIRING", 4)); // Output: PINALSIGYAHRPI
        System.out.println(convert("A", 1));             // Output: A
    }
}
