package java_coding.ExceptionQuestions;

public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            try {
                int x = 10 / 0;   // ArithmeticException
            }
            catch (ArithmeticException e) {
                System.out.println("Inner Catch");
            }
            System.out.println("Outer Try");
        }
        catch (Exception e) {
            System.out.println("Outer Catch");
        }
        finally {
            System.out.println("Outer Finally");
        }
    }
}

