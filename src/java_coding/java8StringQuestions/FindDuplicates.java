package java_coding.java8StringQuestions;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDuplicates {
    public static void main(String[] args){
        List<String> items = Arrays.asList("apple", "banana", "orange", "apple",
                "mango", "banana", "grape");
        Set<String> name = new HashSet<>();
        Set<String> duplicates = items.stream()
                .filter(item -> !name.add(item))
                .collect(Collectors.toSet());
        System.out.println(duplicates);
    }
}
