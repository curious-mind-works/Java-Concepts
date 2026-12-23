package java_coding.java8StringQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortAndRemoveFirstLetter {
    public static void main(String []args){
        String[] fruits = {"apple", "banana", "mango", "orange", "grapes", "pineapple"};
        List<String> result = Arrays.stream(fruits)
                .sorted()
                .map(s -> s.substring(1))
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
