package java_coding.java8Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionEvenAndOdd {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40, 45);
        Map<Boolean, List<Integer>> partitionedNumbers = numbers.stream()
                        .collect(Collectors.partitioningBy(num -> num % 2 == 0));
        System.out.println("Even Numbers:");
        partitionedNumbers.get(true).forEach(System.out::println);
        System.out.println("\nOdd Numbers:");
        partitionedNumbers.get(false).forEach(System.out::println);
    }
}
