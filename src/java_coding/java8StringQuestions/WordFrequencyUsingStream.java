package java_coding.java8StringQuestions;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyUsingStream {
    public static void main(String[] args){
        String input = "Java Stream API makes Java coding simple and Java powerful";
        String[] words = input.split("\\s+");
        Map<String, Long> result = Arrays.stream(words)
                .map(word -> word.toLowerCase())
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
        System.out.println(result);
    }
}
