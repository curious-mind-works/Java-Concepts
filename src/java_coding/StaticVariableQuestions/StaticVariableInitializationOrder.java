package java_coding.StaticVariableQuestions;

public class StaticVariableInitializationOrder {
    static int x = 10;
    static int y;

    static {
        y = x * 2;
    }

    public static void main(String[] args) {
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
