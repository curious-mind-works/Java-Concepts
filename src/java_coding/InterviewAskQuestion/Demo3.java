package java_coding.InterviewAskQuestion;

public class Demo3 {
    static int x = 10;
    static {
        System.out.println("Static Block 1: x = " + x);
        x = x + 5;
    }
    static {
        System.out.println("Static Block 2: x = " + x);
        x *= 2;
    }

    public static void main(String[] args) {
        System.out.println("Main Method : x = " + x);
        x -= 5;
        System.out.println("After change in main : x = " + x);
    }

}
