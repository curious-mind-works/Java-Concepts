package java_coding.java8StringQuestions;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
    public static void main(String []args){
        String str = "The India is the great country";
        String reversed = IntStream.range(0, str.length())
                .mapToObj(i -> str.charAt(str.length()-i -1))
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(reversed);
    }
}

