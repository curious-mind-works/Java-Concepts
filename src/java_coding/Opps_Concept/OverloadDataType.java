package java_coding.Opps_Concept;

public class OverloadDataType {
    void show(int a) {
        System.out.println("Integer method: " + a);
    }

    void show(double a) {
        System.out.println("Double method: " + a);
    }

    public static void main(String[] args) {
        OverloadDataType obj = new OverloadDataType();
        obj.show(10);
        obj.show(10.5);
    }
}
