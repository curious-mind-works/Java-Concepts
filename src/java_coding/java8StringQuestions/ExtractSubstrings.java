package java_coding.java8StringQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtractSubstrings {
    public static void main(String []args) {
        String str = "abc1def2gh3ij4lkm5";
        String[] parts = str.split("\\d+");
        List<String> result = Arrays.stream(parts)
                .filter(s -> s.length() < 3 && !s.isEmpty())
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
