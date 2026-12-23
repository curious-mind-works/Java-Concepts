package java_coding.java8StringQuestions;

import java.util.*;
import java.util.stream.Collectors;

public class FirstRepeatedChar {
    public static void main(String[] args) {
        String input = "canada";

        Set<Character> seen = new HashSet<>();
        Optional<Character> result = input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> !seen.add(c))
                .findFirst();
        result.ifPresent(c ->
                System.out.println("First repeated character: " + c));
    }
}
