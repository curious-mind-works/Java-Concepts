package java_coding.StaticVariableQuestions;

public class StaticVsInstanceVariables {
    static int x = 100;
    int y = 200;

    public static void main(String[] args) {
        StaticVsInstanceVariables obj1 = new StaticVsInstanceVariables();
        StaticVsInstanceVariables obj2 = new StaticVsInstanceVariables();

        obj1.x = 300;
        obj1.y = 400;

        System.out.println("obj2.x = " + obj2.x);
        System.out.println("obj2.y = " + obj2.y);
    }
}

