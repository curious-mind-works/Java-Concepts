package java_coding.stringQuestions;

import java.util.*;

public class PatternMatch {
    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '{' || ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == '}' || ch == ')' || ch == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == '}' && top != '{') ||
                        (ch == ')' && top != '(') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] inputs = {"{}()", "({()})", "{}(", "[]"};
        for (String input : inputs) {
            System.out.println(isBalanced(input));
        }
    }
}

