package java_coding.basicDSAQuestion;

import java.util.HashSet;
import java.util.Set;

public class TwoSum {
    public static void main(String []args){
        int arr[] = {1,2,3,4,5,6,7,8};
        int target = 10;

        Set<Integer> set = new HashSet<>();
        for(int num : arr){
            int currNum = target - num;
            if(set.contains(currNum)){
                System.out.println(target + " = " + currNum + " + " + num);
            }
            set.add(num);
        }

    }
}
