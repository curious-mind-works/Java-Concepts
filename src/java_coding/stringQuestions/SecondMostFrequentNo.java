package java_coding.stringQuestions;

import java.util.HashMap;
import java.util.Map;

public class SecondMostFrequentNo {
    public static void main(String[] args) {
        String str = "aabbbccccddddd";

        // Step 1: Count frequency of each character
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find most frequent and second most frequent
        char mostFrequent = '\0';
        char secondMostFrequent = '\0';
        int max = 0;
        int secondMax = 0;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int freq = entry.getValue();
            char ch = entry.getKey();

            if (freq > max) {
                // Update both max and second max
                secondMax = max;
                secondMostFrequent = mostFrequent;

                max = freq;
                mostFrequent = ch;
            } else if (freq > secondMax && freq < max) {
                secondMax = freq;
                secondMostFrequent = ch;
            }
        }

        // Step 3: Print results
//        System.out.println("Most frequent: " + mostFrequent + " - " + max);
        System.out.println("Second most frequent: " + secondMostFrequent + " - " + secondMax);
    }
}
