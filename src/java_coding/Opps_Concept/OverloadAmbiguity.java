package java_coding.Opps_Concept;

class OverloadAmbiguity {
    void show(int a, float b) {
        System.out.println("int float");
    }

    void show(float a, int b) {
        System.out.println("float int");
    }

    public static void main(String[] args) {
        OverloadAmbiguity obj = new OverloadAmbiguity();
     //   obj.show(10, 10); // ERROR
    }
}
