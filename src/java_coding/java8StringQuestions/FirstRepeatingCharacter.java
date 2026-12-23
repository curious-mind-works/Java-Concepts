package java_coding.java8StringQuestions;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        String str = "Avinashsingh";
        Map<Character, Long> frequencyMap =
                str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(Function.identity(),
                                LinkedHashMap::new, Collectors.counting()));
        frequencyMap.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .findFirst()
                .ifPresent(entry ->
                        System.out.println(entry.getKey() + " = " + entry.getValue()));
    }
}
