package java_coding.java8Questions;

import java.util.Arrays;
import java.util.List;

public class MaxValue {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(10,20,30,40,50);
        Integer result = list.stream()
                .max(Integer::compare)
                .orElse(null);

                 System.out.println(result);

    }
}
