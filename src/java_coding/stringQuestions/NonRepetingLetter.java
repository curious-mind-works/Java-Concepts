package java_coding.stringQuestions;

import java.util.HashMap;

public class NonRepetingLetter {
    public static void main(String[] args) {
        String str = "avinashsinghv";

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(char ch : map.keySet()){
            if(map.get(ch) == 1){
                System.out.println("Non repeating character is : " + ch);
                return;
            }
        }
        System.out.println("No non repeating character found");
    }
}
