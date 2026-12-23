package java_self_practice.practice_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Second {

    public static void main(String[] args)
    {

        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(3);
        list.add(6);
        list.add(7);
        list.add(4);
        list.add(8);
        list.add(5);
        list.add(2);


//        List <Integer> list2 =
//
//                list.stream()
//                        .filter(x -> x % 2 ==0)
//                                .map(x -> x * 2)
//                        .sorted()
//                                        .toList();


        long list2 = list.stream()
                        .filter(x -> x % 2 ==0 )
                                .map(x -> x * 2)
                                        .sorted()
                                                .count();


        System.out.println(list2);


    }
}
