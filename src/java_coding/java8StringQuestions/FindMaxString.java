package java_coding.java8StringQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindMaxString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("AvinashS", "John", "Devid", "Srinivas");
        String maxString = list.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
        System.out.println(maxString);
    }
}
