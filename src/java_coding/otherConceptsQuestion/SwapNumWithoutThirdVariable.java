package java_coding.otherConceptsQuestion;

public class SwapNumWithoutThirdVariable {

    public static void main()
    {

        int a = 10;
        int b = -20;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Value of A : "+a+" Value of B : "+b);





    }

}
