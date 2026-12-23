package java_coding.Opps_Concept;

public class Parent4 {
    Object getValue() {
        return "Parent";
    }
}

class Child4 extends Parent4 {
    String getValue() {
        return "Child";
    }

    public static void main(String[] args) {
        Parent4 obj = new Child4();
        System.out.println(obj.getValue());
    }
}