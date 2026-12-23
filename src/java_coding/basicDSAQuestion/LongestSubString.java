package java_coding.basicDSAQuestion;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {
    public static void main(String []args){
    String str = "abcdabba";
    System.out.println("Length of longest substring: " + findLongestSubstring(str));
    }
    public static int findLongestSubstring(String str) {
        int maxLength = 0;
        int start = 0;

        Set<Character> set = new HashSet<>();
        for(int end=0;end<str.length();end++){
            char currChar = str.charAt(end);
            while(set.contains(currChar)){
                set.remove(str.charAt(start));
                start++;
            }
            set.add(currChar);
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }
}
