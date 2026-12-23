package java_coding.StaticVariableQuestions;

public class StaticBlockwithException {
    static int x;

    static {
        try {
            x = 10 / 0;   // Exception in static block
        } catch (Exception e) {
            x = -1;
        }
    }

    public static void main(String[] args) {
        System.out.println("x = " + x);
    }
}
