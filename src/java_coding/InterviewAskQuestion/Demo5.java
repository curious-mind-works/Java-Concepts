package java_coding.InterviewAskQuestion;

public class Demo5 {
    public static void main(String[] args) {
        try {
            System.out.println("Try");
            int x = 10/0;
        }
        catch (Exception e){
            System.out.println("Catch");
        }
        finally {
            System.out.println("Finally");
        }
    }
}
