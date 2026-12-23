package java_coding.java8Questions;

import java.util.*;
import java.util.stream.Collectors;

public class FlattenListUsingStream {
    public static void main(String[] args){
        List<List<Integer>> listOfList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
        );
        List<Integer> result = listOfList.stream()
                .flatMap(list -> list.stream())
                .collect(Collectors.toList());

        System.out.println("Original list ");
        listOfList.forEach(System.out::println);
        System.out.println("Flatten List ");
        result.forEach(System.out::println);
    }
}
