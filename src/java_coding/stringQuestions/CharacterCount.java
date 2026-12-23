package java_coding.stringQuestions;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String []args){
        String str = "aabbbcccddaa";

        Map<Character, Integer> map = new HashMap<>();
        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);

        }
        for(char ch : map.keySet()){
            System.out.println(ch + " -> " + map.get(ch));
        }
    }
}
