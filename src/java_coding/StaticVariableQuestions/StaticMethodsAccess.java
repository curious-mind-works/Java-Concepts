package java_coding.StaticVariableQuestions;

public class StaticMethodsAccess {
    static int x = 50;

    static void display() {
        System.out.println("x = " + x);
    }

    public static void main(String[] args) {
        display();
    }
}
