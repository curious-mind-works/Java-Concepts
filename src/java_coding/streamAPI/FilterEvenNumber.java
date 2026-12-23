package java_coding.streamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNumber {

    public static void main(String[] args)
    {

        List<Integer> list = new ArrayList<Integer>(List.of(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15));

    // System.out.println(list);

    List<Integer> list2  =  list.stream()
                .filter(x -> x % 2 ==0)
                .collect(Collectors.toList());

    System.out.println(list2);


    }

}
