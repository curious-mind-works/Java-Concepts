package java_coding.Opps_Concept;

class Parent1 {
    void show() {
        System.out.println("Parent method");
    }
}

class Child1 extends Parent1 {
    void show() {
        super.show();
        System.out.println("Child method");
    }

    public static void main(String[] args) {
        Child1 obj = new Child1();
        obj.show();
    }
}
