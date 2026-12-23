package java_coding.Opps_Concept;

class OverloadPromotion {
    void show(int a) {
        System.out.println("int method");
    }

    void show(long a) {
        System.out.println("long method");
    }

    public static void main(String[] args) {
        OverloadPromotion obj = new OverloadPromotion();
        obj.show(10);
        obj.show(10L);
    }
}
