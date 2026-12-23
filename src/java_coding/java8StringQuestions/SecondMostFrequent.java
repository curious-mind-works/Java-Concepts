package java_coding.java8StringQuestions;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondMostFrequent {
    public static void main(String[] args) {
        String str = "aabbbccccddddd";
        Map<Character, Long> frequencyMap = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Map.Entry<Character, Long>> sortedList = frequencyMap.entrySet()
                .stream()
                .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                .collect(Collectors.toList());

        if (sortedList.size() >= 2) {
            Map.Entry<Character, Long> secondMost = sortedList.get(1);
            System.out.println("Second most frequent character: " + secondMost.getKey() +
                    " - " + secondMost.getValue());
        } else {
            System.out.println("Not enough distinct characters to find second most frequent.");
        }
    }
}

