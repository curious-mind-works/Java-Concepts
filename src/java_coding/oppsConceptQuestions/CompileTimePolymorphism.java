package java_coding.oppsConceptQuestions;

class MathOpertion{
    int add(int a, int b){
        return a + b;
    }
    double add(double a, double b){
        return a + b;
    }
}

public class CompileTimePolymorphism {
    public static void main(String []args){
        MathOpertion mo = new MathOpertion();
        System.out.println(mo.add(5, 4));
        System.out.println(mo.add(5.5, 3.5));
    }
}
