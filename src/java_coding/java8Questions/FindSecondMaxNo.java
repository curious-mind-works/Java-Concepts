package java_coding.java8Questions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindSecondMaxNo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Integer result = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(result);
    }
}
