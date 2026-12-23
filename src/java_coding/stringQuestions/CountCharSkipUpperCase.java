package java_coding.stringQuestions;

import java.util.HashMap;

public class CountCharSkipUpperCase {
    public static void main(String[] args) {
        String str = "Avinash singhv";

        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()) {
            if(!Character.isUpperCase(ch) && ch != ' '){
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        for(char ch : map.keySet()){
            System.out.println(ch + " -> " + map.get(ch));
        }
    }
}
