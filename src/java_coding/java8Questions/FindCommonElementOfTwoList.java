package java_coding.java8Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindCommonElementOfTwoList {
    public static void main(String[] args){
        List<Integer> list1 = Arrays.asList(1,2,3,5,6);
        List<Integer>list2 = Arrays.asList(1,2,4,8);
        List<Integer>result = list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
