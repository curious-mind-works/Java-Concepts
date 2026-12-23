package java_coding.java8StringQuestions;

import java.util.*;
import java.util.stream.*;

public class FirstOccurrenceMapping {
    public static void main(String[] args) {
        List<String> words = Arrays.asList(
                "apple", "ant", "banana", "ball", "bat",
                "umbrella", "orange", "owl"
        );
        Map<Character, String> result =
                words.stream()
                        .collect(Collectors.toMap(
                                word -> word.charAt(0),
                                word -> word,
                                (existing, replacement) -> existing,
                                LinkedHashMap::new
                        ));
        System.out.println(result);
    }
}
