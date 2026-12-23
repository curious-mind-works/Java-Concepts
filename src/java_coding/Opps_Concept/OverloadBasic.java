package java_coding.Opps_Concept;

public class OverloadBasic {
    void add(int a, int b) {
        System.out.println("Sum of 2 numbers: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Sum of 3 numbers: " + (a + b + c));
    }

    public static void main(String[] args) {
        OverloadBasic obj = new OverloadBasic();
        obj.add(2, 3);
        obj.add(1, 2, 3);
    }
}
