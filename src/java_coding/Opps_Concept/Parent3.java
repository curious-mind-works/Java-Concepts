package java_coding.Opps_Concept;

public class Parent3 {
    static void show() {
        System.out.println("Parent static method");
    }
}

class Child3 extends Parent3 {
    static void show() {
        System.out.println("Child static method");
    }

    public static void main(String[] args) {
        Parent3 obj = new Child3();
        obj.show();
    }
}