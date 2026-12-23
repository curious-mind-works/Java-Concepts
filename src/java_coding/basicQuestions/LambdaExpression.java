package java_coding.basicQuestions;

@FunctionalInterface
interface WelcomeMessage{
    void sayWelcome();
}
public class LambdaExpression{
    public static void main(String []args){
        WelcomeMessage meassage = () -> System.out.println("Welcome to Java");
        meassage.sayWelcome();
    }
}
