package java_coding.ExceptionQuestions;

public class ExceptionNotCaught {
    public static void main(String[] args) {
        try {
            String s = null;
            System.out.println(s.length());  // NullPointerException
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        finally {
            System.out.println("Finally Block");
        }
    }
}
