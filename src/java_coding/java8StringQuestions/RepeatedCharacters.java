package java_coding.java8StringQuestions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepeatedCharacters {
    public static void main(String[] args){
        String str = "Hyderabad";
        Map<Character, Long> charCount = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));
        charCount.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .findFirst()
                .ifPresent(e -> System.out.println("Repeating character is : " + e.getKey() + " - " +  e.getValue()));
    }
}
