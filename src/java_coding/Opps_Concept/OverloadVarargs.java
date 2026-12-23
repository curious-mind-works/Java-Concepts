package java_coding.Opps_Concept;

public class OverloadVarargs {
    void show(int... a) {
        System.out.println("Varargs method");
    }

    void show(int a, int b) {
        System.out.println("Two arguments method");
    }

    public static void main(String[] args) {
        OverloadVarargs obj = new OverloadVarargs();
        obj.show(10, 20);
    }
}
