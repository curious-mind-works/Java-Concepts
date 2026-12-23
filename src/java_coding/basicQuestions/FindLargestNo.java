package java_coding.basicQuestions;

public class FindLargestNo {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 45;

        int max = a;
        if(b > max){
            max = b;
        } if(c > max) {
            max = c;
        }
        System.out.println(max);
    }
}
