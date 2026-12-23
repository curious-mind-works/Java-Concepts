package java_coding.InterviewAskQuestion;

class A{
    A(){
        System.out.println("A");
    }
}
class B extends A{
    B(){
        System.out.println("B");
    }
}

public class Demo4 {
    public static void main(String[] args) {
        new B();
    }
}
