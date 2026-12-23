package java_coding.basicDSAQuestion;

public class FibonacciRecursion {
    public static int fib(int n){
        if(n <= 1){
            return n;
        }
        return fib(n -1) + (n - 2);
    }
    public static void main(String []args){
        int n = 10;
        for(int i=0;i<n;i++) {
            System.out.println(fib(i));
        }
    }
}
