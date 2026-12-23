package java_coding.stringQuestions;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentNumber {
    public static void main(String []args){
        String str = "aabbbccccddddd";

        Map<Character, Integer>map = new HashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        char mostFrequent = '\0';
        int max = 0;
        for(Map.Entry<Character, Integer> result : map.entrySet()){
            if(result.getValue() > max){
                max = result.getValue();
                mostFrequent = result.getKey();
            }
        }
        System.out.println(mostFrequent + " - " + max);
    }
}
