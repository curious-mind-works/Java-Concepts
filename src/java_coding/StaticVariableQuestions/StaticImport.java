package java_coding.StaticVariableQuestions;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class StaticImport {
    public static void main(String[] args) {
        System.out.println(sqrt(16));   // No need for Math.sqrt
        System.out.println(pow(2, 3));  // No need for Math.pow
    }
}
