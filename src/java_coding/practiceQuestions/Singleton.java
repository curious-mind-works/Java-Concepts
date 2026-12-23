package java_coding.practiceQuestions;


public class Singleton {
    private static Singleton singleInstance;

    private Singleton(){
        System.out.println("Single instace create ! ");
    }
    public static Singleton getInstance(){
        if(singleInstance == null){
            singleInstance = new Singleton();
        }
        return singleInstance;
    }
    public void showMsg(){
        System.out.println("Hello from Singleton");
    }

    public static void main(String[] args){
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        obj1.showMsg();
        System.out.println(obj1 == obj2);
    }
}
