package java_coding.StaticVariableQuestions;

public class MultipleStaticBlocks {
    static int x;

    static {
        x = 5;
        System.out.println("First static block");
    }

    static {
        x = 10;
        System.out.println("Second static block");
    }

    public static void main(String[] args) {
        System.out.println("x = " + x);
    }
}
