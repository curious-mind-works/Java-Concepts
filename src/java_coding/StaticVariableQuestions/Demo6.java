package java_coding.StaticVariableQuestions;


public class Demo6 {
    static {
        System.out.println("Static Block Executed");
    }

    public Demo6() {
        System.out.println("Constructor Executed");
    }

    public static void main(String[] args) {
        new Demo6();
        new Demo6();
    }
}

