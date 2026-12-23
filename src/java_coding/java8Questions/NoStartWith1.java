package java_coding.java8Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NoStartWith1 {
    public static void main(String[] args){
       List<Integer> list = Arrays.asList(11,12,22,23,25,15);
       List<String>result = list.stream()
               .map(String::valueOf)
               .filter(s -> s.startsWith("1"))
               .collect(Collectors.toList());
       System.out.println(result);
    }
}
