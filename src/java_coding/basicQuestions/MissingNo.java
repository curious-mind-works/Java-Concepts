package java_coding.basicQuestions;

public class MissingNo {
    public static void main(String[] args){
        int []arr = {1,2,3,4,6,7,8};
        int n = 8;
        System.out.println(missing(arr, n));
    }
    public static int missing(int []arr, int n){
        int totalNo = n*(n+1)/2;
        int actualNo = 0;

        for(int num : arr){
            actualNo +=num;
        }
        return totalNo - actualNo;
    }
}
