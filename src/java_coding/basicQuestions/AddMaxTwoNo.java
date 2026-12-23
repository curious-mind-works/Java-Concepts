package java_coding.basicQuestions;

import java.util.Arrays;
import java.util.Collections;

public class AddMaxTwoNo {
    public static void main(String []args) {
        Integer[] arr = {5, 10, 15, 20, 25};
        Arrays.sort(arr, Collections.reverseOrder());
        int result = arr[0] + arr[1];
        System.out.println(result);
    }
}
