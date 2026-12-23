package java_coding.basicDSAQuestion;

import java.util.HashSet;
import java.util.Set;

public class FindTargetNo {
    public static void main(String[] args) {
        int[] list = {1,3,5,6,9,8,4};
        int target = 5;
        Set<Integer> set = new HashSet<>();
        for(int num : list){
            set.add(num);
        }
        if(set.contains(target)){
            System.out.println("Target is : " + target);
        }else {
            System.out.println("Target is not found ");
        }
    }
}
